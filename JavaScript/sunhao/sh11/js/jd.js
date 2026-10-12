/* ==========================================================================
   仿京东首页脚本
   包含：轮播图、楼层 Tab 切换、返回顶部、秒杀倒计时（源自 sh11.html）
   纯原生 JS，无任何依赖
   ========================================================================== */
(function () {
  "use strict";

  /* ======================================================================
     一、轮播图
     ====================================================================== */
  function initSlider() {
    var slider = document.getElementById("slider");
    var list = document.getElementById("sliderList");
    var indicator = document.getElementById("sliderIndicator");
    var prev = document.getElementById("sliderPrev");
    var next = document.getElementById("sliderNext");

    if (!slider || !list || !indicator) return;

    var slides = list.children;
    var dots = indicator.children;
    var total = slides.length;
    var index = 0;
    var timer = null;
    var INTERVAL = 4000;

    if (total === 0) return;

    function show(i) {
      // 处理循环边界
      index = (i + total) % total;

      for (var k = 0; k < total; k++) {
        slides[k].classList.remove("active");
        if (dots[k]) dots[k].classList.remove("active");
      }

      slides[index].classList.add("active");
      if (dots[index]) dots[index].classList.add("active");
    }

    function play() {
      stop();
      timer = setInterval(function () {
        show(index + 1);
      }, INTERVAL);
    }

    function stop() {
      if (timer) {
        clearInterval(timer);
        timer = null;
      }
    }

    // 左右箭头
    if (prev) {
      prev.addEventListener("click", function (e) {
        e.preventDefault();
        show(index - 1);
        play();
      });
    }

    if (next) {
      next.addEventListener("click", function (e) {
        e.preventDefault();
        show(index + 1);
        play();
      });
    }

    // 圆点点击
    for (var i = 0; i < dots.length; i++) {
      (function (n) {
        dots[n].addEventListener("click", function () {
          show(n);
          play();
        });
      })(i);
    }

    // 鼠标移入暂停，移出继续
    slider.addEventListener("mouseenter", stop);
    slider.addEventListener("mouseleave", play);

    // 页面隐藏时停止，避免后台空转
    document.addEventListener("visibilitychange", function () {
      if (document.hidden) {
        stop();
      } else {
        play();
      }
    });

    show(0);
    play();
  }

  /* ======================================================================
     二、楼层 Tab 切换（热门 / 新品 / 性价比）
     ====================================================================== */
  function initFloorTabs() {
    var groups = document.querySelectorAll(".floor-tab");

    Array.prototype.forEach.call(groups, function (tabGroup) {
      var tabs = tabGroup.querySelectorAll("li");

      // 注意：.floor-tab 与 .floor-bd 是兄弟节点，不是祖先关系，
      // 因此不能用 closest()。这里向上找到承载本楼层的 .floor 容器再向下查。
      var floorRoot = tabGroup.parentNode; // .floor-hd
      while (floorRoot && !floorRoot.classList.contains("floor")) {
        floorRoot = floorRoot.parentNode;
      }
      var floorBd = floorRoot ? floorRoot.querySelector(".floor-bd") : null;

      if (!floorBd) return;

      Array.prototype.forEach.call(tabs, function (tab) {
        tab.addEventListener("click", function () {
          var targetId = tab.getAttribute("data-tab");
          var target = document.getElementById(targetId);

          if (!target) return;

          // 切换 tab 高亮
          Array.prototype.forEach.call(tabs, function (t) {
            t.classList.remove("active");
          });
          tab.classList.add("active");

          // 切换内容面板：先全部隐藏，再显示目标
          var panels = floorBd.querySelectorAll(".floor-goods");
          Array.prototype.forEach.call(panels, function (p) {
            p.classList.add("hide");
          });
          target.classList.remove("hide");
        });
      });
    });
  }

  /* ======================================================================
     三、返回顶部
     ====================================================================== */
  function initBackTop() {
    var btn = document.getElementById("backTop");
    if (!btn) return;

    var ticking = false;

    function update() {
      var top = window.pageYOffset || document.documentElement.scrollTop;
      if (top > 400) {
        btn.classList.add("show");
      } else {
        btn.classList.remove("show");
      }
      ticking = false;
    }

    window.addEventListener(
      "scroll",
      function () {
        if (!ticking) {
          ticking = true;
          window.requestAnimationFrame(update);
        }
      },
      { passive: true }
    );

    btn.addEventListener("click", function () {
      window.scrollTo({ top: 0, behavior: "smooth" });
    });

    update();
  }

  /* ======================================================================
     四、京东秒杀倒计时（源自 sh11.html，已重构）
     ====================================================================== */
  function initSeckill() {
    var elClock = document.getElementById("clock");
    var elShi = document.getElementById("shi");
    var elFen = document.getElementById("fen");
    var elMiao = document.getElementById("miao");

    if (!elClock || !elShi || !elFen || !elMiao) return;

    // 秒杀场次表：start 含、end 不含
    var SESSIONS = [
      { start: 6, end: 8, label: "8:00" },
      { start: 8, end: 10, label: "10:00" },
      { start: 10, end: 12, label: "12:00" },
      { start: 12, end: 14, label: "14:00" },
      { start: 14, end: 16, label: "16:00" },
      { start: 16, end: 18, label: "18:00" },
      { start: 18, end: 20, label: "20:00" },
      { start: 20, end: 22, label: "22:00" },
      { start: 22, end: 24, label: "0:00" }
    ];

    var timer = null;

    function pad(n) {
      return n < 10 ? "0" + n : "" + n;
    }

    function tick() {
      var now = new Date();
      var nowHour = now.getHours();

      // 找出当前所处场次
      var session = null;
      for (var i = 0; i < SESSIONS.length; i++) {
        if (nowHour >= SESSIONS[i].start && nowHour < SESSIONS[i].end) {
          session = SESSIONS[i];
          break;
        }
      }

      timer = null;

      if (!session) {
        // 0:00 - 5:59 处于秒杀间隙
        elClock.innerHTML = "暂无";
        elShi.innerHTML = "--";
        elFen.innerHTML = "--";
        elMiao.innerHTML = "--";
        timer = setTimeout(tick, 1000);
        return;
      }

      elClock.innerHTML = session.label;

      // 计算到本场结束的剩余毫秒数
      var end = new Date(now.getTime());
      end.setMinutes(0, 0, 0);
      end.setHours(session.end);

      var lag = end.getTime() - now.getTime();
      if (lag < 0) lag = 0;

      var totalSec = Math.floor(lag / 1000);
      var hour = Math.floor(totalSec / 3600);
      var minute = Math.floor((totalSec % 3600) / 60);
      var second = totalSec % 60;

      elShi.innerHTML = pad(hour);
      elFen.innerHTML = pad(minute);
      elMiao.innerHTML = pad(second);

      timer = setTimeout(tick, 1000);
    }

    tick();

    // 页面隐藏时暂停，切回来立刻刷新
    document.addEventListener("visibilitychange", function () {
      if (document.hidden) {
        if (timer) {
          clearTimeout(timer);
          timer = null;
        }
      } else if (!timer) {
        tick();
      }
    });
  }

  /* ======================================================================
     启动
     ====================================================================== */
  function init() {
    initSlider();
    initFloorTabs();
    initBackTop();
    initSeckill();
  }

  if (document.readyState === "loading") {
    document.addEventListener("DOMContentLoaded", init);
  } else {
    init();
  }
})();
