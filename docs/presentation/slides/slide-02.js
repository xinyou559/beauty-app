// slide-02.js - 目录页
const pptxgen = require("pptxgenjs");

const slideConfig = {
  type: 'toc',
  index: 2,
  title: '目录'
};

function createSlide(pres, theme) {
  const slide = pres.addSlide();
  slide.background = { color: theme.bg };

  // Page title - "目录"
  slide.addText("目录", {
    x: 0.5, y: 0.4, w: 9, h: 0.7,
    fontSize: 36, fontFace: "Microsoft YaHei",
    color: theme.primary, bold: true
  });

  // Decorative accent line under title
  slide.addShape(pres.shapes.RECTANGLE, {
    x: 0.5, y: 1.0, w: 0.8, h: 0.06,
    fill: { color: theme.accent }
  });

  // Table of contents items
  const tocItems = [
    { num: "01", title: "平台架构", desc: "角色体系与系统模块" },
    { num: "02", title: "核心流程", desc: "预约、支付、订单流转" },
    { num: "03", title: "商业机制", desc: "分销佣金、商户结算" },
    { num: "04", title: "会员体系", desc: "等级、余额、成长值" }
  ];

  const startY = 1.5;
  const itemHeight = 0.9;
  const itemGap = 0.15;

  tocItems.forEach((item, index) => {
    const yPos = startY + index * (itemHeight + itemGap);

    // Number circle
    slide.addShape(pres.shapes.OVAL, {
      x: 0.5, y: yPos + 0.15, w: 0.55, h: 0.55,
      fill: { color: theme.secondary }
    });

    // Number text
    slide.addText(item.num, {
      x: 0.5, y: yPos + 0.15, w: 0.55, h: 0.55,
      fontSize: 16, fontFace: "Arial",
      color: "FFFFFF", bold: true,
      align: "center", valign: "middle"
    });

    // Section title
    slide.addText(item.title, {
      x: 1.25, y: yPos + 0.1, w: 4, h: 0.45,
      fontSize: 22, fontFace: "Microsoft YaHei",
      color: theme.primary, bold: true,
      valign: "middle"
    });

    // Section description
    slide.addText(item.desc, {
      x: 1.25, y: yPos + 0.5, w: 5, h: 0.35,
      fontSize: 14, fontFace: "Microsoft YaHei",
      color: theme.secondary, bold: false,
      valign: "top"
    });

    // Decorative line
    slide.addShape(pres.shapes.RECTANGLE, {
      x: 1.25, y: yPos + 0.85, w: 7.5, h: 0.015,
      fill: { color: theme.light }
    });
  });

  // Right side decorative element - vertical accent bar
  slide.addShape(pres.shapes.RECTANGLE, {
    x: 9.2, y: 1.5, w: 0.08, h: 3.2,
    fill: { color: theme.accent }
  });

  // Decorative circles on right
  slide.addShape(pres.shapes.OVAL, {
    x: 8.3, y: 1.8, w: 0.4, h: 0.4,
    fill: { color: theme.light, transparency: 50 }
  });

  slide.addShape(pres.shapes.OVAL, {
    x: 8.6, y: 2.5, w: 0.25, h: 0.25,
    fill: { color: theme.accent, transparency: 40 }
  });

  slide.addShape(pres.shapes.OVAL, {
    x: 8.2, y: 3.3, w: 0.35, h: 0.35,
    fill: { color: theme.secondary, transparency: 60 }
  });

  // Page number badge (circle) at x:9.3, y:5.1
  slide.addShape(pres.shapes.OVAL, {
    x: 9.3, y: 5.1, w: 0.4, h: 0.4,
    fill: { color: theme.accent }
  });

  slide.addText("2", {
    x: 9.3, y: 5.1, w: 0.4, h: 0.4,
    fontSize: 12, fontFace: "Arial",
    color: "FFFFFF", bold: true,
    align: "center", valign: "middle"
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
    bg: "caf0f8"
  };
  createSlide(pres, theme);
  pres.writeFile({ fileName: "slide-02-preview.pptx" });
}

module.exports = { createSlide, slideConfig };
