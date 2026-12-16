// 获取 ul 容器
const ulContent = document.getElementById('content');

async function getNewsData() {
  try {
    // 1. 发送异步请求
    const response = await fetch('./news.json');
    
    const newsData = await response.json();

    let htmlStr = ''; 

    // 3. 遍历数据并拼接 HTML
    for (let i = 0; i < newsData.length; i++) {
      let item = newsData[i];

      htmlStr += `
        <li>
          <div class="picture">
            <img class="Monograph" src="${item.img}" alt="" />
          </div>
          <div class="info">
            <h3>
              <img class="icon-hot" src="images/icon.png" />
              <span>${item.title}</span>
            </h3>
            <div class="binfo">
              <span>${item.news}</span>
              <span>${item.newsTime}</span>
            </div>
            <div class="detailFont">
              ${item.detail}
            </div>
          </div>
        </li>
      `;
    }

    ulContent.innerHTML = htmlStr;

  } catch (error) {
    // 如果出错，在这里捕获
    console.error('获取数据失败:', error);
    ulContent.innerHTML = '<li>数据加载失败，请检查是否使用本地服务器运行。</li>';
  }
}

//调用这个异步函数，启动程序
getNewsData();