/**
 * slide-06.js - 用户预约流程
 * 展示用户从浏览服务到完成核销的完整预约流程
 */

const PptxGenJS = require("pptxgenjs");

// 样式配置 - Soft & Balanced
const FONT_CH = "Microsoft YaHei";
const FONT_EN = "Arial";
const LAYOUT = { width: 10, height: 5.625 };

/**
 * 添加页码徽章
 */
function addPageBadge(slide, x, y, pageNum, COLORS) {
  slide.addShape("ellipse", {
    x, y, w: 0.4, h: 0.4,
    fill: { color: COLORS.secondary },
    line: { width: 0 }
  });
  slide.addText(pageNum, {
    x, y, w: 0.4, h: 0.4,
    fontSize: 12,
    fontFace: FONT_EN,
    color: COLORS.white,
    bold: true,
    align: "center",
    valign: "center",
    margin: 0
  });
}

/**
 * 生成幻灯片
 */
function createSlide(pres, theme) {
  // 配色方案 - 使用 theme 或默认值
  const COLORS = theme || {
    primary: "03045e",
    secondary: "0077b6",
    accent: "00b4d8",
    light: "90e0ef",
    bg: "caf0f8",
    white: "FFFFFF",
    dark: "023047",
    gray: "6699a0"
  };

  const slide = pres.addSlide();

  // 背景
  slide.addShape("rect", {
    x: 0, y: 0, w: LAYOUT.width, h: LAYOUT.height,
    fill: { color: COLORS.bg }
  });

  // 顶部装饰条
  slide.addShape("rect", {
    x: 0, y: 0, w: LAYOUT.width, h: 0.08,
    fill: { color: COLORS.primary }
  });

  // 标题
  slide.addText("用户预约流程", {
    x: 0.4, y: 0.25, w: 9.2, h: 0.5,
    fontSize: 24,
    fontFace: FONT_CH,
    color: COLORS.primary,
    bold: true,
    align: "left",
    valign: "middle",
    margin: 0
  });

  // 副标题装饰线
  slide.addShape("rect", {
    x: 0.4, y: 0.75, w: 1.2, h: 0.04,
    fill: { color: COLORS.accent }
  });

  // ========== 时间线流程配置 ==========
  const timelineY = 1.6;        // 时间线主轴Y位置
  const stepStartX = 0.5;      // 起始X
  const stepCount = 5;         // 步骤数量
  const stepWidth = 1.5;       // 每个步骤的宽度
  const arrowWidth = 0.4;      // 箭头宽度
  const totalWidth = stepCount * stepWidth + (stepCount - 1) * arrowWidth;
  const spacing = (LAYOUT.width - totalWidth - 0.8) / (stepCount + 1);

  // 流程步骤数据
  const steps = [
    {
      num: "1",
      title: "浏览服务",
      desc: "用户浏览首页/分类\n查看服务项目\n（价格、时长、简介）"
    },
    {
      num: "2",
      title: "选择技师",
      desc: "选择预约技师\n系统展示该时段\n空闲的技师列表"
    },
    {
      num: "3",
      title: "选择时段",
      desc: "选择预约时间段\n系统进行\n时段冲突检测"
    },
    {
      num: "4",
      title: "确认支付",
      desc: "选择支付方式\n（会员余额/微信支付）\n完成支付"
    },
    {
      num: "5",
      title: "到店核销",
      desc: "生成订单二维码\n用户到店\n技师扫码核销"
    }
  ];

  // 绘制时间线主轴
  const axisY = timelineY + 0.65;
  const axisStartX = stepStartX + stepWidth / 2;
  const axisEndX = axisStartX + (stepWidth + arrowWidth) * (stepCount - 1) + stepWidth / 2;

  slide.addShape("rect", {
    x: axisStartX,
    y: axisY - 0.03,
    w: axisEndX - axisStartX,
    h: 0.06,
    fill: { color: COLORS.light },
    line: { width: 0 }
  });

  // 绘制每个步骤
  steps.forEach((step, index) => {
    const stepX = stepStartX + index * (stepWidth + arrowWidth);
    const centerX = stepX + stepWidth / 2;
    const circleY = axisY - 0.25;
    const circleSize = 0.5;

    // 步骤圆圈背景
    slide.addShape("ellipse", {
      x: centerX - circleSize / 2,
      y: circleY,
      w: circleSize,
      h: circleSize,
      fill: { color: COLORS.secondary },
      line: { width: 0 }
    });

    // 步骤编号
    slide.addText(step.num, {
      x: centerX - circleSize / 2,
      y: circleY,
      w: circleSize,
      h: circleSize,
      fontSize: 18,
      fontFace: FONT_EN,
      color: COLORS.white,
      bold: true,
      align: "center",
      valign: "center",
      margin: 0
    });

    // 步骤标题卡片
    const cardW = 1.4;
    const cardH = 0.4;
    const cardX = centerX - cardW / 2;
    const cardY = circleY - cardH - 0.15;

    slide.addShape("roundRect", {
      x: cardX,
      y: cardY,
      w: cardW,
      h: cardH,
      fill: { color: COLORS.primary },
      line: { width: 0 },
      rectRadius: 0.08
    });

    slide.addText(step.title, {
      x: cardX,
      y: cardY,
      w: cardW,
      h: cardH,
      fontSize: 12,
      fontFace: FONT_CH,
      color: COLORS.white,
      bold: true,
      align: "center",
      valign: "center",
      margin: 0
    });

    // 步骤描述卡片
    const descW = 1.5;
    const descH = 1.1;
    const descX = centerX - descW / 2;
    const descY = circleY + circleSize + 0.2;

    slide.addShape("roundRect", {
      x: descX,
      y: descY,
      w: descW,
      h: descH,
      fill: { color: COLORS.white },
      line: { color: COLORS.light, width: 1 },
      rectRadius: 0.1
    });

    slide.addText(step.desc, {
      x: descX + 0.08,
      y: descY + 0.08,
      w: descW - 0.16,
      h: descH - 0.16,
      fontSize: 9,
      fontFace: FONT_CH,
      color: COLORS.dark,
      align: "center",
      valign: "top",
      margin: 0
    });

    // 箭头（除最后一个步骤外）
    if (index < stepCount - 1) {
      const arrowX = stepX + stepWidth + (arrowWidth - 0.25) / 2;
      const arrowY = axisY - 0.12;
      slide.addShape("rightArrow", {
        x: arrowX,
        y: arrowY,
        w: 0.25,
        h: 0.24,
        fill: { color: COLORS.accent },
        line: { width: 0 }
      });
    }
  });

  // ========== 底部流程总结条 ==========
  const summaryY = 4.55;

  slide.addShape("roundRect", {
    x: 0.4, y: summaryY, w: 8.5, h: 0.5,
    fill: { color: COLORS.white, transparency: 50 },
    line: { color: COLORS.light, width: 1 },
    rectRadius: 0.08
  });

  slide.addText("预约流程：", {
    x: 0.5, y: summaryY, w: 0.9, h: 0.5,
    fontSize: 10,
    fontFace: FONT_CH,
    color: COLORS.secondary,
    bold: true,
    align: "left",
    valign: "middle",
    margin: 0
  });

  const summaryText = "浏览服务 → 选择技师 → 选择时段 → 确认支付 → 到店核销";
  slide.addText(summaryText, {
    x: 1.4, y: summaryY, w: 7.3, h: 0.5,
    fontSize: 10,
    fontFace: FONT_CH,
    color: COLORS.dark,
    align: "left",
    valign: "middle",
    margin: 0
  });

  // ========== 页码徽章 ==========
  addPageBadge(slide, 9.3, 5.1, "6", COLORS);

  return slide;
}

// 导出生成函数
module.exports = { createSlide, COLORS: null, LAYOUT };
