package com.example.shandongapp.data;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.example.shandongapp.model.ContentItem;
import com.example.shandongapp.model.User;

import java.util.ArrayList;
import java.util.List;

/**
 * 山东 APP 本地数据库。
 * 首次创建数据库时写入景点和美食预置数据，所有条件查询均使用参数绑定。
 */
public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "shandong.db";
    private static final int DATABASE_VERSION = 1;
    private static DatabaseHelper instance;

    public static synchronized DatabaseHelper getInstance(Context context) {
        if (instance == null) {
            instance = new DatabaseHelper(context.getApplicationContext());
        }
        return instance;
    }

    private DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onConfigure(SQLiteDatabase db) {
        super.onConfigure(db);
        db.setForeignKeyConstraintsEnabled(true);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE users (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "username TEXT NOT NULL UNIQUE COLLATE NOCASE," +
                "password TEXT NOT NULL," +
                "created_at INTEGER NOT NULL)");
        db.execSQL("CREATE TABLE spots (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "title TEXT NOT NULL," +
                "summary TEXT NOT NULL," +
                "detail TEXT NOT NULL," +
                "image TEXT NOT NULL," +
                "tags TEXT NOT NULL)");
        db.execSQL("CREATE TABLE foods (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "title TEXT NOT NULL," +
                "summary TEXT NOT NULL," +
                "detail TEXT NOT NULL," +
                "image TEXT NOT NULL," +
                "tags TEXT NOT NULL)");
        db.execSQL("CREATE TABLE favorites (" +
                "user_id INTEGER NOT NULL," +
                "item_type TEXT NOT NULL CHECK(item_type IN ('spot','food'))," +
                "item_id INTEGER NOT NULL," +
                "PRIMARY KEY(user_id, item_type, item_id)," +
                "FOREIGN KEY(user_id) REFERENCES users(id) ON DELETE CASCADE)");
        seedSpots(db);
        seedFoods(db);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS favorites");
        db.execSQL("DROP TABLE IF EXISTS foods");
        db.execSQL("DROP TABLE IF EXISTS spots");
        db.execSQL("DROP TABLE IF EXISTS users");
        onCreate(db);
    }

    /** 注册成功返回用户 id，重名或失败返回 -1。 */
    public long registerUser(String username, String password) {
        ContentValues values = new ContentValues();
        values.put("username", username);
        values.put("password", password);
        values.put("created_at", System.currentTimeMillis());
        return getWritableDatabase().insert("users", null, values);
    }

    public boolean isUsernameExists(String username) {
        try (Cursor cursor = getReadableDatabase().query("users", new String[]{"id"},
                "username = ? COLLATE NOCASE", new String[]{username},
                null, null, null, "1")) {
            return cursor.moveToFirst();
        }
    }

    public User authenticate(String username, String password) {
        try (Cursor cursor = getReadableDatabase().query("users",
                new String[]{"id", "username"},
                "username = ? COLLATE NOCASE AND password = ?",
                new String[]{username, password}, null, null, null, "1")) {
            if (cursor.moveToFirst()) {
                return new User(cursor.getLong(0), cursor.getString(1));
            }
            return null;
        }
    }

    public List<ContentItem> getSpots() {
        return queryItems(ContentItem.TYPE_SPOT, -1);
    }

    public List<ContentItem> getFoods() {
        return queryItems(ContentItem.TYPE_FOOD, -1);
    }

    public ContentItem getItemById(String itemType, int itemId) {
        List<ContentItem> result = queryItems(itemType, itemId);
        return result.isEmpty() ? null : result.get(0);
    }

    private List<ContentItem> queryItems(String itemType, int itemId) {
        List<ContentItem> items = new ArrayList<>();
        String table = tableFor(itemType);
        String selection = itemId > 0 ? "id = ?" : null;
        String[] args = itemId > 0 ? new String[]{String.valueOf(itemId)} : null;
        try (Cursor cursor = getReadableDatabase().query(table, null, selection, args,
                null, null, "id ASC")) {
            while (cursor.moveToNext()) {
                items.add(itemFromCursor(cursor, itemType));
            }
        }
        return items;
    }

    public List<ContentItem> getRelatedItems(String itemType, int excludedId) {
        List<ContentItem> items = new ArrayList<>();
        String sql = "SELECT * FROM " + tableFor(itemType) +
                " WHERE id != ? ORDER BY RANDOM() LIMIT 3";
        try (Cursor cursor = getReadableDatabase().rawQuery(sql,
                new String[]{String.valueOf(excludedId)})) {
            while (cursor.moveToNext()) {
                items.add(itemFromCursor(cursor, itemType));
            }
        }
        return items;
    }

    public List<ContentItem> searchItems(String keyword) {
        List<ContentItem> items = new ArrayList<>();
        String pattern = "%" + keyword + "%";
        String sql = "SELECT 'spot' AS item_type, id, title, summary, detail, image, tags " +
                "FROM spots WHERE title LIKE ? OR summary LIKE ? OR tags LIKE ? " +
                "UNION ALL SELECT 'food', id, title, summary, detail, image, tags " +
                "FROM foods WHERE title LIKE ? OR summary LIKE ? OR tags LIKE ?";
        String[] args = new String[]{pattern, pattern, pattern, pattern, pattern, pattern};
        try (Cursor cursor = getReadableDatabase().rawQuery(sql, args)) {
            while (cursor.moveToNext()) {
                items.add(new ContentItem(cursor.getInt(1), cursor.getString(2),
                        cursor.getString(3), cursor.getString(4), cursor.getString(5),
                        cursor.getString(6), cursor.getString(0)));
            }
        }
        return items;
    }

    public boolean isFavorite(long userId, String itemType, int itemId) {
        try (Cursor cursor = getReadableDatabase().query("favorites", new String[]{"item_id"},
                "user_id = ? AND item_type = ? AND item_id = ?",
                new String[]{String.valueOf(userId), itemType, String.valueOf(itemId)},
                null, null, null, "1")) {
            return cursor.moveToFirst();
        }
    }

    public boolean addFavorite(long userId, String itemType, int itemId) {
        ContentValues values = new ContentValues();
        values.put("user_id", userId);
        values.put("item_type", itemType);
        values.put("item_id", itemId);
        return getWritableDatabase().insert("favorites", null, values) != -1;
    }

    public boolean removeFavorite(long userId, String itemType, int itemId) {
        return getWritableDatabase().delete("favorites",
                "user_id = ? AND item_type = ? AND item_id = ?",
                new String[]{String.valueOf(userId), itemType, String.valueOf(itemId)}) > 0;
    }

    public List<ContentItem> getFavorites(long userId) {
        List<ContentItem> items = new ArrayList<>();
        String sql = "SELECT f.item_type, s.id, s.title, s.summary, s.detail, s.image, s.tags " +
                "FROM favorites f JOIN spots s ON f.item_type = 'spot' AND f.item_id = s.id " +
                "WHERE f.user_id = ? UNION ALL " +
                "SELECT f.item_type, d.id, d.title, d.summary, d.detail, d.image, d.tags " +
                "FROM favorites f JOIN foods d ON f.item_type = 'food' AND f.item_id = d.id " +
                "WHERE f.user_id = ?";
        String userArg = String.valueOf(userId);
        try (Cursor cursor = getReadableDatabase().rawQuery(sql, new String[]{userArg, userArg})) {
            while (cursor.moveToNext()) {
                items.add(new ContentItem(cursor.getInt(1), cursor.getString(2),
                        cursor.getString(3), cursor.getString(4), cursor.getString(5),
                        cursor.getString(6), cursor.getString(0)));
            }
        }
        return items;
    }

    private ContentItem itemFromCursor(Cursor cursor, String itemType) {
        return new ContentItem(cursor.getInt(cursor.getColumnIndexOrThrow("id")),
                cursor.getString(cursor.getColumnIndexOrThrow("title")),
                cursor.getString(cursor.getColumnIndexOrThrow("summary")),
                cursor.getString(cursor.getColumnIndexOrThrow("detail")),
                cursor.getString(cursor.getColumnIndexOrThrow("image")),
                cursor.getString(cursor.getColumnIndexOrThrow("tags")), itemType);
    }

    private String tableFor(String itemType) {
        if (ContentItem.TYPE_SPOT.equals(itemType)) return "spots";
        if (ContentItem.TYPE_FOOD.equals(itemType)) return "foods";
        throw new IllegalArgumentException("未知内容类型: " + itemType);
    }

    private void seedSpots(SQLiteDatabase db) {
        insertContent(db, "spots", "泰山", "五岳之首，在云海与石刻间读懂齐鲁气象。",
                "泰山以雄、奇、险、秀闻名，是中华民族精神的重要象征。登山线路串联红门、中天门、十八盘与南天门，沿途古建筑和摩崖石刻记录着两千余年的封禅与游览历史。\n\n推荐清晨从红门出发，预留充足时间登顶玉皇顶。山顶温差明显，即使夏季也应准备外套；观看日出前请留意天气与景区开放信息。",
                "spot_taishan", "世界遗产,五岳之首,登山");
        insertContent(db, "spots", "曲阜三孔", "孔庙、孔府、孔林，走进儒家文化的精神原乡。",
                "曲阜三孔由孔庙、孔府和孔林组成，是纪念孔子、传承儒家文化的重要场所。孔庙建筑规制严整，大成殿气势庄重；孔府展现传统官衙与内宅结合的格局；孔林则保存着丰富的碑刻与古树。\n\n游览时可重点关注礼制建筑、碑刻书法与家国伦理，配合讲解更能理解仁、礼等思想如何影响中国人的生活。",
                "spot_qufu", "儒家文化,古建筑,研学");
        insertContent(db, "spots", "青岛栈桥", "伸入胶州湾的城市名片，尽览红瓦绿树与碧海蓝天。",
                "青岛栈桥始建于清代，桥身从海岸伸向海湾，尽端的回澜阁具有鲜明的民族建筑特色。这里既能眺望小青岛，也适合欣赏青岛老城区的天际线。\n\n周边可串联天主教堂、大学路与八大关。冬季常有海鸥聚集，观赏时不投喂高盐食品，共同保护海滨生态。",
                "spot_zhanqiao", "海滨风光,城市地标,摄影");
        insertContent(db, "spots", "趵突泉", "三窟并发、水涌若轮，感受泉城济南的灵动底色。",
                "趵突泉位于济南中心城区，是七十二名泉的重要代表。泉池三股水翻涌不息，周边泺源堂、观澜亭与沧园共同构成典雅的园林空间。\n\n泉水文化与济南人的日常紧密相连。游览后可步行前往泉城广场或护城河，体验家家泉水、户户垂杨的城市意境。",
                "spot_baotu", "泉城,园林,济南");
        insertContent(db, "spots", "蓬莱阁", "丹崖山上的千年名阁，邂逅山海之间的仙境想象。",
                "蓬莱阁坐落在烟台蓬莱丹崖山巅，建筑群依山傍海，与弥陀寺、龙王宫等共同组成独特的文化景观。海市蜃楼的传说让这里自古便被赋予仙境色彩。\n\n登阁可远眺黄渤海域与长山列岛。海边风力较强，建议选择晴朗天气游览，并将戚继光故里等周边文化点位纳入行程。",
                "spot_penglai", "名阁,海洋文化,传说");
        insertContent(db, "spots", "刘公岛", "一座海岛浓缩近代风云，也守住威海湾的清澈海景。",
                "刘公岛位于威海湾口，既有森林覆盖的自然景观，也保存着与中国近代海军相关的重要史迹。甲午战争相关展陈以史料提醒人们铭记历史、珍爱和平。\n\n岛内适合安排半日至一日行程，可结合博物馆、历史建筑与海滨步道参观。乘坐游船时请遵守安全提示并关注班次。",
                "spot_liugong", "近代史,海岛,爱国教育");
        insertContent(db, "spots", "台儿庄古城", "运河桨声映灯火，在南北交融的街巷里遇见古城新生。",
                "台儿庄古城依京杭大运河而建，汇聚北方大院、徽派建筑、水乡街巷等多样风格。这里既展示运河商贸文化，也保留着台儿庄大战相关历史记忆。\n\n白天适合探访展馆与古码头，入夜后灯光映在水面，呈现不同于白昼的运河风情。尊重历史展陈空间，文明参观。",
                "spot_taierzhuang", "大运河,夜景,古城");
        insertContent(db, "spots", "崂山", "海上名山第一，山岩、道观与茶园共绘青岛东境。",
                "崂山濒临黄海，以山海相连的花岗岩地貌和深厚的道教文化著称。太清、仰口、巨峰等游览区域各具特色，可依据体力和时间选择线路。\n\n崂山绿茶也是地方风物的重要组成部分。徒步时应沿开放步道前行，不擅自进入未开发区域，雨天注意防滑。",
                "spot_laoshan", "海上名山,道教,徒步");
        insertContent(db, "spots", "大明湖", "一城山色半城湖，在荷柳之间慢读济南。",
                "大明湖由济南众泉汇流而成，湖面开阔，历下亭、铁公祠、超然楼等景观点缀其间。历代文人留下丰富题咏，使自然景观与文学记忆相互映照。\n\n建议沿湖慢行，春赏柳、夏观荷、秋看芦花。与趵突泉、曲水亭街串联，可形成一条完整的泉城文化步行线路。",
                "spot_daminghu", "湖泊,诗词,城市漫游");
        insertContent(db, "spots", "青州古城", "古九州之一，在青石街巷中触摸海岱都会的悠久文脉。",
                "青州历史悠久，古城内传统街巷、牌坊与老字号共同保留着浓郁的生活气息。青州博物馆珍藏的龙兴寺佛教造像等文物，展现了海岱地区灿烂的艺术成就。\n\n古城适合慢游，可品尝地方小吃、观察传统建筑细节，并通过博物馆了解青州在不同历史时期的交通与文化地位。",
                "spot_qingzhou", "古九州,博物馆,非遗");
    }

    private void seedFoods(SQLiteDatabase db) {
        insertContent(db, "foods", "煎饼卷大葱", "薄韧粮香遇上爽脆葱白，是最有山东辨识度的家常味道。",
                "山东煎饼多以杂粮磨糊摊制，薄而有韧性，麦香与豆香朴实自然。卷入大葱、酱料及应季配菜后，口感层次鲜明，也体现了齐鲁饮食勤俭、包容的特点。\n\n不同地区的煎饼在原料和软硬上各有差异。初次尝试可少量加入酱料，再依口味搭配鸡蛋、蔬菜或肉类。",
                "food_jianbing", "非遗,主食,杂粮");
        insertContent(db, "foods", "德州扒鸡", "五香入骨、肉烂脱骨，一只烧鸡承载鲁北铁路记忆。",
                "德州扒鸡以造型完整、色泽金黄、肉质酥软著称。制作需经造型、油炸、卤煮等多道工序，多种香料与老汤共同形成醇厚风味。\n\n它因铁路交通而走向全国，是旅途中广受欢迎的山东特产。购买时注意生产日期和保存条件，拆封后尽快食用。",
                "food_paji", "老字号,鲁北,卤味");
        insertContent(db, "foods", "济南把子肉", "浓油赤酱五花香，配一碗米饭就是踏实的泉城日常。",
                "把子肉通常选用带皮五花肉，以酱油、糖色和香料炖煮至软糯。肉块厚实却不失形，肥而不腻、瘦而不柴，汤汁尤其适合拌饭。\n\n传统吃法常搭配虎皮鸡蛋、豆腐和时蔬。它并非宴席上的繁复大菜，而是济南街巷里温暖、直接的生活滋味。",
                "food_bazirou", "济南味道,米饭搭档,炖菜");
        insertContent(db, "foods", "青岛海鲜", "清蒸白灼见本真，一口鲜甜读懂黄海馈赠。",
                "青岛沿海盛产蛤蜊、扇贝、虾蟹和多种海鱼，当地烹饪重视鲜活与原味，清蒸、白灼和家常炖煮都很常见。辣炒蛤蜊则兼具鲜香与市井气息。\n\n选择正规市场或餐厅，按当季品种点餐。海鲜务必充分加热，特殊体质人群应根据自身情况合理选择。",
                "food_haixian", "胶东菜,时令,海滨");
        insertContent(db, "foods", "潍坊肉火烧", "酥皮层层裹肉香，热气腾腾是鸢都早餐的仪式感。",
                "潍坊肉火烧以手工面饼包裹调味肉馅，经煎烙或烘烤形成外皮酥香、内馅多汁的口感。出炉后麦香、肉香与葱香相互融合。\n\n它常与豆腐脑或咸粥搭配，是当地经典早餐。刚出炉温度较高，食用前稍作放置，小心内馅烫口。",
                "food_huoshao", "早餐,酥香,潍坊");
        insertContent(db, "foods", "周村烧饼", "薄如秋叶、芝麻满铺，酥脆声里有百年商埠烟火。",
                "周村烧饼以薄、香、酥、脆闻名，圆饼表面密布芝麻，入口碎而不硬。制作讲究和面、成形、贴炉和火候，体现了传统手工技艺的精细。\n\n淄博周村曾是重要商贸集镇，烧饼也随商旅传播。密封保存有助于保持酥脆，是便于携带的地方伴手礼。",
                "food_shaobing", "非遗,伴手礼,淄博");
        insertContent(db, "foods", "烟台焖子", "地瓜淀粉煎出焦壳，蒜香麻汁拌匀地道烟台风味。",
                "烟台焖子以地瓜淀粉制成块状，再切小煎至外层微焦、内部软糯。食用时加入麻汁、蒜泥、虾油等调料，兼有焦香、蒜香与海鲜风味。\n\n判断焖子口感的关键在外壳与内里形成的对比。街边小摊与老字号各有配方，适合少量多样地品尝。",
                "food_menzi", "街头小吃,烟台,蒜香");
        insertContent(db, "foods", "孔府菜", "诗礼入馔、器皿有度，一席菜呈现儒家礼序与匠心。",
                "孔府菜是鲁菜的重要代表，讲究选料、刀工、火候和宴席礼仪。部分菜品的命名与历史典故、诗礼文化相关，呈现饮食与礼制的紧密联系。\n\n体验孔府菜不仅是品尝味道，也可了解传统宴席秩序和鲁菜技法。具体菜品会随季节与餐厅安排有所不同。",
                "food_kongfu", "鲁菜,礼食文化,宴席");
        insertContent(db, "foods", "微山湖全鱼宴", "湖鲜百味汇一席，展现运河与湿地滋养的饮食智慧。",
                "微山湖水域辽阔，鱼类、莲藕和菱角等物产丰富。全鱼宴运用蒸、煮、炸、熘等技法，根据不同食材设计菜品，体现湖区居民物尽其用的智慧。\n\n湖鲜讲究时令，点餐可按人数合理搭配，避免浪费。游览湖区时选择正规经营场所，共同维护湿地生态。",
                "food_quanyu", "湖鲜,宴席,微山湖");
        insertContent(db, "foods", "单县羊肉汤", "汤色乳白、鲜而不膻，一碗热汤暖透鲁西南清晨。",
                "单县羊肉汤以汤色乳白、香味醇厚著称，制作重视选料、焯水与熬煮火候。羊肉软烂，汤味鲜美，通常搭配烧饼或面食食用。\n\n地方食客常依口味加入葱花、香菜或辣椒。不同店铺风味略有差别，宜选择卫生条件良好的餐馆趁热品尝。",
                "food_yangrou", "汤品,鲁西南,早餐");
    }

    private void insertContent(SQLiteDatabase db, String table, String title,
                               String summary, String detail, String image, String tags) {
        ContentValues values = new ContentValues();
        values.put("title", title);
        values.put("summary", summary);
        values.put("detail", detail);
        values.put("image", image);
        values.put("tags", tags);
        db.insert(table, null, values);
    }
}
