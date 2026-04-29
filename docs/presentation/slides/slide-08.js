/**
 * slide-08.js - 支付体系
 * 展示两种支付方式对比及金额分配
 */

const PptxGenJS = require("pptxgenjs");

// 样式配置 - Soft & Balanced
const FONT_CH = "Microsoft YaHei";
const FONT_EN = "Arial";
const LAYOUT = { width: 10, height: 5.625 };

/**
 * 添加页码徽章
 */
function addPageBadge(slide, x, y, pageNum, colors) {
  slide.addShape("ellipse", {
    x, y, w: 0.4, h: 0.4,
    fill: { color: colors.secondary },
    line: { width: 0 }
  });
  slide.addText(pageNum, {
    x, y, w: 0.4, h: 0.4,
    fontSize: 12,
    fontFace: FONT_EN,
    color: colors.white,
    bold: true,
    align: "center",
    valign: "center",
    margin: 0
  });
}

/**
 * 创建流程步骤项
 */
function addStepItem(slide, x, y, stepNum, stepText, accentColor, colors) {
  // 步骤编号圆圈
  slide.addShape("ellipse", {
    x, y, w: 0.28, h: 0.28,
    fill: { color: accentColor },
    line: { width: 0 }
  });
  slide.addText(stepNum, {
    x, y, w: 0.28, h: 0.28,
    fontSize: 10,
    fontFace: FONT_EN,
    color: colors.white,
    bold: true,
    align: "center",
    valign: "center",
    margin: 0
  });

  // 步骤文字
  slide.addText(stepText, {
    x: x + 0.38, y: y, w: 3.6, h: 0.28,
    fontSize: 11,
    fontFace: FONT_CH,
    color: colors.dark,
    align: "left",
    valign: "center",
    margin: 0
  });
}

/**
 * 创建金额分配表格行
 */
function addTableRow(slide, x, y, w, h, label, amount, isHeader, bgColor, colors) {
  slide.addShape("rect", {
    x, y, w, h,
    fill: { color: bgColor },
    line: { color: colors.light, width: 1 }
  });
  slide.addText(label, {
    x, y, w: w * 0.6, h,
    fontSize: 11,
    fontFace: FONT_CH,
    color: colors.dark,
    bold: isHeader,
    align: "center",
    valign: "center",
    margin: 0
  });
  slide.addText(amount, {
    x: x + w * 0.6, y, w: w * 0.4, h,
    fontSize: 11,
    fontFace: FONT_EN,
    color: isHeader ? colors.white : colors.secondary,
    bold: isHeader,
    align: "center",
    valign: "center",
    margin: 0
  });
}

/**
 * 生成幻灯片
 */
function createSlide(pres, theme) {
  // 配色方案 - 支持 theme 覆盖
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
  slide.addText("支付体系", {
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

  // ========== 左侧：会员余额支付 ==========
  const leftX = 0.4;
  const colWidth = 4.3;
  const cardY = 1.0;
  const cardH = 2.4;

  // 左侧卡片背景
  slide.addShape("roundRect", {
    x: leftX, y: cardY, w: colWidth, h: cardH,
    fill: { color: COLORS.white, transparency: 50 },
    line: { color: COLORS.light, width: 1.5 },
    rectRadius: 0.12
  });

  // 左侧标题栏
  slide.addShape("rect", {
    x: leftX, y: cardY, w: colWidth, h: 0.4,
    fill: { color: COLORS.primary },
    line: { width: 0 }
  });
  // 圆角顶部处理
  slide.addShape("roundRect", {
    x: leftX, y: cardY, w: colWidth, h: 0.5,
    fill: { color: COLORS.primary },
    line: { width: 0 },
    rectRadius: 0.12
  });
  slide.addShape("rect", {
    x: leftX, y: cardY + 0.3, w: colWidth, h: 0.2,
    fill: { color: COLORS.primary },
    line: { width: 0 }
  });

  slide.addText("方式一：会员余额支付", {
    x: leftX, y: cardY + 0.05, w: colWidth, h: 0.4,
    fontSize: 14,
    fontFace: FONT_CH,
    color: COLORS.white,
    bold: true,
    align: "center",
    valign: "middle",
    margin: 0
  });

  // 左侧流程步骤
  const leftSteps = [
    "用户选择余额支付",
    "系统检查余额是否充足",
    "充足则扣减余额，生成订单",
    "返回订单二维码"
  ];

  leftSteps.forEach((step, index) => {
    addStepItem(slide, leftX + 0.25, cardY + 0.6 + index * 0.42, String(index + 1), step, COLORS.primary, COLORS);
  });

  // ========== 右侧：微信支付 ==========
  const rightX = 5.3;

  // 右侧卡片背景
  slide.addShape("roundRect", {
    x: rightX, y: cardY, w: colWidth, h: cardH,
    fill: { color: COLORS.white, transparency: 50 },
    line: { color: COLORS.light, width: 1.5 },
    rectRadius: 0.12
  });

  // 右侧标题栏
  slide.addShape("roundRect", {
    x: rightX, y: cardY, w: colWidth, h: 0.5,
    fill: { color: COLORS.secondary },
    line: { width: 0 },
    rectRadius: 0.12
  });
  slide.addShape("rect", {
    x: rightX, y: cardY + 0.3, w: colWidth, h: 0.2,
    fill: { color: COLORS.secondary },
    line: { width: 0 }
  });

  slide.addText("方式二：微信支付", {
    x: rightX, y: cardY + 0.05, w: colWidth, h: 0.4,
    fontSize: 14,
    fontFace: FONT_CH,
    color: COLORS.white,
    bold: true,
    align: "center",
    valign: "middle",
    margin: 0
  });

  // 右侧流程步骤
  const rightSteps = [
    "用户选择微信支付",
    "调用微信支付统一下单接口",
    "微信支付回调确认",
    "生成订单，返回二维码"
  ];

  rightSteps.forEach((step, index) => {
    addStepItem(slide, rightX + 0.25, cardY + 0.6 + index * 0.42, String(index + 1), step, COLORS.secondary, COLORS);
  });

  // ========== 底部：金额分配示例 ==========
  const tableY = 3.6;
  const tableX = 0.4;
  const tableW = 9.2;
  const tableH = 1.35;

  // 金额分配标题
  slide.addText("金额分配示例（用户支付100元）", {
    x: tableX, y: tableY - 0.35, w: tableW, h: 0.3,
    fontSize: 12,
    fontFace: FONT_CH,
    color: COLORS.primary,
    bold: true,
    align: "left",
    valign: "middle",
    margin: 0
  });

  // 表格背景
  slide.addShape("roundRect", {
    x: tableX, y: tableY, w: tableW, h: tableH,
    fill: { color: COLORS.white, transparency: 40 },
    line: { color: COLORS.light, width: 1 },
    rectRadius: 0.1
  });

  // 表头行
  const headerH = 0.35;
  const rowH = 0.32;
  const col1W = tableW * 0.35;
  const col2W = tableW * 0.25;
  const col3W = tableW * 0.25;
  const col4W = tableW * 0.15;

  // 表头背景
  slide.addShape("rect", {
    x: tableX, y: tableY, w: tableW, h: headerH,
    fill: { color: COLORS.secondary },
    line: { width: 0 }
  });

  // 表头文字
  slide.addText("分配项", {
    x: tableX, y: tableY, w: col1W, h: headerH,
    fontSize: 11,
    fontFace: FONT_CH,
    color: COLORS.white,
    bold: true,
    align: "center",
    valign: "center",
    margin: 0
  });
  slide.addText("金额", {
    x: tableX + col1W, y: tableY, w: col2W, h: headerH,
    fontSize: 11,
    fontFace: FONT_CH,
    color: COLORS.white,
    bold: true,
    align: "center",
    valign: "center",
    margin: 0
  });
  slide.addText("说明", {
    x: tableX + col1W + col2W, y: tableY, w: col3W, h: headerH,
    fontSize: 11,
    fontFace: FONT_CH,
    color: COLORS.white,
    bold: true,
    align: "center",
    valign: "center",
    margin: 0
  });

  // 数据行
  const dataRows = [
    { item: "平台抽佣", amount: "20元", desc: "平台服务费" },
    { item: "商户实收", amount: "75元", desc: "扣除佣金后" },
    { item: "分销佣金", amount: "5元", desc: "推广奖励" }
  ];

  dataRows.forEach((row, index) => {
    const rowY = tableY + headerH + index * rowH;
    const rowBg = index % 2 === 0 ? COLORS.white : COLORS.light;

    // 行背景
    slide.addShape("rect", {
      x: tableX, y: rowY, w: tableW, h: rowH,
      fill: { color: rowBg },
      line: { color: COLORS.light, width: 0.5 }
    });

    // 分配项
    slide.addText(row.item, {
      x: tableX, y: rowY, w: col1W, h: rowH,
      fontSize: 11,
      fontFace: FONT_CH,
      color: COLORS.dark,
      align: "center",
      valign: "center",
      margin: 0
    });

    // 金额
    slide.addText(row.amount, {
      x: tableX + col1W, y: rowY, w: col2W, h: rowH,
      fontSize: 11,
      fontFace: FONT_EN,
      color: COLORS.accent,
      bold: true,
      align: "center",
      valign: "center",
      margin: 0
    });

    // 说明
    slide.addText(row.desc, {
      x: tableX + col1W + col2W, y: rowY, w: col3W, h: rowH,
      fontSize: 10,
      fontFace: FONT_CH,
      color: COLORS.gray,
      align: "center",
      valign: "center",
      margin: 0
    });

    // 百分比
    const percent = index === 0 ? "20%" : index === 1 ? "75%" : "5%";
    slide.addText(percent, {
      x: tableX + col1W + col2W + col3W, y: rowY, w: col4W, h: rowH,
      fontSize: 10,
      fontFace: FONT_EN,
      color: COLORS.secondary,
      align: "center",
      valign: "center",
      margin: 0
    });
  });

  // ========== 页码徽章 ==========
  addPageBadge(slide, 9.3, 5.1, "8", COLORS);

  return slide;
}

// 导出生成函数
module.exports = { createSlide, LAYOUT };
