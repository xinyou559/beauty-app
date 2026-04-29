/**
 * slide-11.js - 会员体系内容页
 * 展示会员等级、余额、成长值三大核心模块及会员权益表格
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
 * 创建模块卡片
 */
function addModuleCard(slide, x, y, w, h, title, items, iconEmoji, colors) {
  // 卡片背景
  slide.addShape("roundRect", {
    x, y, w, h,
    fill: { color: colors.white, transparency: 30 },
    line: { color: colors.light, width: 1 },
    rectRadius: 0.12
  });

  // 左侧装饰条
  slide.addShape("rect", {
    x, y, w: 0.06, h,
    fill: { color: colors.accent }
  });

  // 标题区域
  slide.addText(title, {
    x: x + 0.15, y: y + 0.08, w: w - 0.25, h: 0.32,
    fontSize: 12,
    fontFace: FONT_CH,
    color: colors.primary,
    bold: true,
    align: "left",
    valign: "middle",
    margin: 0
  });

  // 分隔线
  slide.addShape("rect", {
    x: x + 0.15, y: y + 0.4, w: w - 0.3, h: 0.02,
    fill: { color: colors.light }
  });

  // 内容项
  items.forEach((item, index) => {
    const itemY = y + 0.5 + index * 0.28;

    // 小圆点
    slide.addShape("ellipse", {
      x: x + 0.18, y: itemY + 0.08, w: 0.08, h: 0.08,
      fill: { color: colors.accent },
      line: { width: 0 }
    });

    // 内容文字
    slide.addText(item, {
      x: x + 0.32, y: itemY, w: w - 0.45, h: 0.25,
      fontSize: 9,
      fontFace: FONT_CH,
      color: colors.dark,
      align: "left",
      valign: "middle",
      margin: 0
    });
  });
}

/**
 * 生成幻灯片
 */
function createSlide(pres, theme) {
  const colors = theme || {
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
    fill: { color: colors.bg }
  });

  // 顶部装饰条
  slide.addShape("rect", {
    x: 0, y: 0, w: LAYOUT.width, h: 0.08,
    fill: { color: colors.primary }
  });

  // 标题
  slide.addText("会员体系", {
    x: 0.4, y: 0.25, w: 9.2, h: 0.5,
    fontSize: 24,
    fontFace: FONT_CH,
    color: colors.primary,
    bold: true,
    align: "left",
    valign: "middle",
    margin: 0
  });

  // 副标题装饰线
  slide.addShape("rect", {
    x: 0.4, y: 0.75, w: 1.2, h: 0.04,
    fill: { color: colors.accent }
  });

  // ========== 左侧三大核心模块 ==========
  const cardW = 2.8;
  const cardH = 1.3;
  const cardGap = 0.15;
  const cardStartX = 0.4;
  const cardY = 1.0;

  // 模块1：会员等级
  addModuleCard(slide, cardStartX, cardY, cardW, cardH, "会员等级", [
    "根据成长值划分等级",
    "不同等级享不同权益",
    "成长值来源：充值+消费"
  ], null, colors);

  // 模块2：会员余额
  addModuleCard(slide, cardStartX + cardW + cardGap, cardY, cardW, cardH, "会员余额", [
    "余额充值（微信支付）",
    "余额支付（下单时扣减）",
    "余额变动日志"
  ], null, colors);

  // 模块3：成长值体系
  addModuleCard(slide, cardStartX + 2 * (cardW + cardGap), cardY, cardW, cardH, "成长值体系", [
    "充值成长值：按充值金额",
    "消费成长值：按消费金额",
    "等级自动判定与升级"
  ], null, colors);

  // ========== 右侧会员权益表格 ==========
  const tableX = 0.4;
  const tableY = 2.5;
  const tableW = 9.2;
  const tableH = 2.6;

  // 表格背景
  slide.addShape("roundRect", {
    x: tableX, y: tableY, w: tableW, h: tableH,
    fill: { color: colors.white, transparency: 30 },
    line: { color: colors.light, width: 1 },
    rectRadius: 0.12
  });

  // 表格标题
  slide.addText("会员权益示例", {
    x: tableX + 0.2, y: tableY + 0.1, w: tableW - 0.4, h: 0.35,
    fontSize: 14,
    fontFace: FONT_CH,
    color: colors.primary,
    bold: true,
    align: "left",
    valign: "middle",
    margin: 0
  });

  // 表头
  const headerY = tableY + 0.5;
  const headerH = 0.35;
  const colWidths = [1.6, 2.0, 5.6]; // 等级、成长值门槛、权益
  const colX = [tableX + 0.2, tableX + 0.2 + 1.6, tableX + 0.2 + 1.6 + 2.0];

  // 表头背景
  slide.addShape("roundRect", {
    x: tableX + 0.2, y: headerY, w: tableW - 0.4, h: headerH,
    fill: { color: colors.secondary },
    line: { width: 0 },
    rectRadius: 0.08
  });

  // 表头文字
  const headers = ["等级", "成长值门槛", "权益"];
  headers.forEach((header, index) => {
    slide.addText(header, {
      x: colX[index], y: headerY, w: colWidths[index], h: headerH,
      fontSize: 11,
      fontFace: FONT_CH,
      color: colors.white,
      bold: true,
      align: "center",
      valign: "center",
      margin: 0
    });
  });

  // 表格数据
  const memberData = [
    { level: "普通会员", threshold: "0", benefit: "基础权益" },
    { level: "银卡会员", threshold: "500", benefit: "9.5折" },
    { level: "金卡会员", threshold: "2000", benefit: "9折" },
    { level: "钻石会员", threshold: "5000", benefit: "8.5折" }
  ];

  const rowH = 0.4;
  const rowGap = 0.08;

  memberData.forEach((row, index) => {
    const rowY = headerY + headerH + rowGap + index * (rowH + rowGap);
    const isEven = index % 2 === 0;

    // 行背景
    slide.addShape("roundRect", {
      x: tableX + 0.2, y: rowY, w: tableW - 0.4, h: rowH,
      fill: { color: isEven ? colors.light : colors.white, transparency: isEven ? 50 : 30 },
      line: { width: 0 },
      rectRadius: 0.06
    });

    // 等级
    let levelColor = colors.dark;
    if (row.level === "银卡会员") levelColor = colors.gray;
    if (row.level === "金卡会员") levelColor = "d4af37";
    if (row.level === "钻石会员") levelColor = colors.accent;

    slide.addText(row.level, {
      x: colX[0], y: rowY, w: colWidths[0], h: rowH,
      fontSize: 10,
      fontFace: FONT_CH,
      color: levelColor,
      bold: true,
      align: "center",
      valign: "center",
      margin: 0
    });

    // 成长值门槛
    slide.addText(row.threshold, {
      x: colX[1], y: rowY, w: colWidths[1], h: rowH,
      fontSize: 10,
      fontFace: FONT_CH,
      color: colors.dark,
      align: "center",
      valign: "center",
      margin: 0
    });

    // 权益
    slide.addText(row.benefit, {
      x: colX[2], y: rowY, w: colWidths[2], h: rowH,
      fontSize: 10,
      fontFace: FONT_CH,
      color: colors.dark,
      align: "center",
      valign: "center",
      margin: 0
    });
  });

  // ========== 页码徽章 ==========
  addPageBadge(slide, 9.3, 5.1, "11", colors);

  return slide;
}

// 导出生成函数
module.exports = { createSlide, LAYOUT };
