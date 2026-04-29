/**
 * slide-01.js - 封面页
 * 美业多商户SaaS平台 - 业务流程介绍
 */

const pptxgen = require("pptxgenjs");

const slideConfig = {
  type: 'cover',
  index: 1,
  title: '封面'
};

// 配色方案 - Pure Tech Blue
const COLORS = {
  primary: "03045e",   // 深蓝
  secondary: "0077b6", // 中蓝
  accent: "00b4d8",    // 亮蓝
  light: "90e0ef",     // 浅蓝
  bg: "caf0f8",        // 极浅蓝
  white: "FFFFFF",
  dark: "023047",
  gray: "6699a0"
};

/**
 * 创建封面页幻灯片
 */
function createSlide(pres, theme) {
  const slide = pres.addSlide();

  // 背景 - 浅蓝色
  slide.addShape(pres.shapes.RECTANGLE, {
    x: 0, y: 0, w: 10, h: 5.625,
    fill: { color: theme.bg }
  });

  // 左侧主标题区域背景（半透明白色）
  slide.addShape(pres.shapes.RECTANGLE, {
    x: 0, y: 0, w: 6.2, h: 5.625,
    fill: { color: theme.white, transparency: 50 }
  });

  // 顶部装饰条
  slide.addShape(pres.shapes.RECTANGLE, {
    x: 0, y: 0, w: 10, h: 0.1,
    fill: { color: theme.primary }
  });

  // 主标题 - 美业多商户SaaS平台
  slide.addText("美业多商户SaaS平台", {
    x: 0.6, y: 1.6, w: 5.5, h: 0.9,
    fontSize: 40,
    fontFace: "Microsoft YaHei",
    color: theme.primary,
    bold: true,
    align: "left",
    valign: "middle",
    margin: 0
  });

  // 副标题 - 业务流程介绍
  slide.addText("业务流程介绍", {
    x: 0.6, y: 2.5, w: 5.5, h: 0.6,
    fontSize: 28,
    fontFace: "Microsoft YaHei",
    color: theme.secondary,
    bold: true,
    align: "left",
    valign: "middle",
    margin: 0
  });

  // 标题下方装饰线
  slide.addShape(pres.shapes.RECTANGLE, {
    x: 0.6, y: 3.2, w: 2.0, h: 0.06,
    fill: { color: theme.accent }
  });

  // 副标题描述
  slide.addText("多商户美容服务预约与管理平台", {
    x: 0.6, y: 3.5, w: 5.5, h: 0.5,
    fontSize: 16,
    fontFace: "Microsoft YaHei",
    color: theme.dark,
    bold: false,
    align: "left",
    valign: "middle",
    margin: 0
  });

  // 日期
  slide.addText("2026年4月", {
    x: 0.6, y: 4.5, w: 3, h: 0.4,
    fontSize: 14,
    fontFace: "Microsoft YaHei",
    color: theme.gray,
    bold: false,
    align: "left",
    valign: "middle",
    margin: 0
  });

  // ========== 右侧几何装饰图形 ==========

  // 大圆形装饰 - 右上角
  slide.addShape(pres.shapes.OVAL, {
    x: 7.2, y: -0.8, w: 3.5, h: 3.5,
    fill: { color: theme.light, transparency: 50 }
  });

  // 中圆形装饰 - 右侧中部
  slide.addShape(pres.shapes.OVAL, {
    x: 8.0, y: 2.0, w: 2.0, h: 2.0,
    fill: { color: theme.accent, transparency: 40 }
  });

  // 小圆形装饰 - 右下角
  slide.addShape(pres.shapes.OVAL, {
    x: 6.8, y: 3.8, w: 1.2, h: 1.2,
    fill: { color: theme.secondary, transparency: 50 }
  });

  // 最小的圆形装饰
  slide.addShape(pres.shapes.OVAL, {
    x: 9.0, y: 4.2, w: 0.6, h: 0.6,
    fill: { color: theme.primary, transparency: 60 }
  });

  // 垂直装饰条
  slide.addShape(pres.shapes.RECTANGLE, {
    x: 6.5, y: 1.0, w: 0.08, h: 3.5,
    fill: { color: theme.accent }
  });

  // 水平装饰线 - 右下
  slide.addShape(pres.shapes.RECTANGLE, {
    x: 7.5, y: 5.0, w: 2.0, h: 0.04,
    fill: { color: theme.secondary }
  });

  // 小方块装饰
  slide.addShape(pres.shapes.RECTANGLE, {
    x: 8.8, y: 1.2, w: 0.35, h: 0.35,
    fill: { color: theme.secondary, transparency: 30 }
  });

  slide.addShape(pres.shapes.RECTANGLE, {
    x: 7.8, y: 4.5, w: 0.25, h: 0.25,
    fill: { color: theme.accent, transparency: 50 }
  });

  return slide;
}

// Standalone preview
if (require.main === module) {
  const pres = new pptxgen();
  pres.layout = 'LAYOUT_16x9';
  const theme = {
    primary: "03045e",
    secondary: "0077b6",
    accent: "00b4d8",
    light: "90e0ef",
    bg: "caf0f8",
    white: "FFFFFF",
    dark: "023047",
    gray: "6699a0"
  };
  createSlide(pres, theme);
  pres.writeFile({ fileName: "output/slide-01-preview.pptx" })
    .then(() => console.log("Created: output/slide-01-preview.pptx"));
}

module.exports = { createSlide, slideConfig };
