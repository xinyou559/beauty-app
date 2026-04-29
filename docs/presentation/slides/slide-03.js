/**
 * slide-03.js - 平台概述内容页
 * 标题：平台概述
 * 内容：4类角色 + 3个系统模块
 */

const pptxgen = require("pptxgenjs");

// 配色方案 - Pure Tech Blue
const COLORS = {
  primary: "03045e",
  secondary: "0077b6",
  accent: "00b4d8",
  light: "90e0ef",
  bg: "caf0f8"
};

// 字体配置
const FONTS = {
  title: "Microsoft YaHei",
  body: "Microsoft YaHei",
  english: "Arial"
};

/**
 * 创建平台概述幻灯片
 */
function createSlide(pres, theme) {
  const slide = pres.addSlide();
  const colors = theme || COLORS;

  // 设置幻灯片背景色
  slide.background = { color: colors.bg };

  // ========== 标题区域 ==========
  slide.addShape(pres.shapes.RECTANGLE, {
    x: 0.5, y: 0.4, w: 0.08, h: 0.5,
    fill: { color: colors.accent }
  });

  slide.addText("平台概述", {
    x: 0.7, y: 0.35, w: 4, h: 0.6,
    fontSize: 28, fontFace: FONTS.title, color: colors.primary, bold: true, margin: 0
  });

  // ========== 左侧：4类角色 (2x2卡片布局) ==========
  const cardW = 2.1, cardH = 1.7, cardGap = 0.2;
  const roles = [
    { icon: "用户", title: "C端用户", desc: "消费者，通过小程序预约和购买服务" },
    { icon: "平台", title: "平台运营方", desc: "负责平台整体运营和商家管理" },
    { icon: "商户", title: "商户", desc: "商家入驻，管理技师和服务项目" },
    { icon: "技师", title: "技师", desc: "提供服务，支持抢单和派单模式" }
  ];

  roles.forEach((role, index) => {
    const col = index % 2;
    const row = Math.floor(index / 2);
    const cardX = 0.5 + col * (cardW + cardGap);
    const cardY = 1.2 + row * (cardH + cardGap);

    slide.addShape(pres.shapes.ROUNDED_RECTANGLE, {
      x: cardX, y: cardY, w: cardW, h: cardH,
      fill: { color: "FFFFFF" },
      line: { color: colors.light, width: 1 },
      rectRadius: 0.1
    });

    slide.addText(role.icon, {
      x: cardX, y: cardY + 0.2, w: cardW, h: 0.5,
      fontSize: 24, align: "center", valign: "middle"
    });

    slide.addText(role.title, {
      x: cardX + 0.1, y: cardY + 0.75, w: cardW - 0.2, h: 0.35,
      fontSize: 14, fontFace: FONTS.title, color: colors.primary, bold: true, align: "center"
    });

    slide.addText(role.desc, {
      x: cardX + 0.1, y: cardY + 1.1, w: cardW - 0.2, h: 0.5,
      fontSize: 10, fontFace: FONTS.body, color: colors.secondary, align: "center"
    });
  });

  // ========== 右侧：3个系统模块 ==========
  const rightX = 5.3, moduleH = 1.3, moduleGap = 0.2;
  const modules = [
    { icon: "小程序", title: "微信小程序", subtitle: "用户端", desc: "C端用户预约、下单、支付" },
    { icon: "管理", title: "后台管理系统", subtitle: "运营 + 商户", desc: "平台运营与商户管理" },
    { icon: "API", title: "API服务端", subtitle: "服务层", desc: "业务逻辑与数据服务" }
  ];

  modules.forEach((mod, index) => {
    const modY = 1.2 + index * (moduleH + moduleGap);

    slide.addShape(pres.shapes.ROUNDED_RECTANGLE, {
      x: rightX, y: modY, w: 4.2, h: moduleH,
      fill: { color: "FFFFFF" },
      line: { color: colors.light, width: 1 },
      rectRadius: 0.1
    });

    slide.addShape(pres.shapes.RECTANGLE, {
      x: rightX, y: modY, w: 0.06, h: moduleH,
      fill: { color: colors.accent }
    });

    slide.addText(mod.icon, {
      x: rightX + 0.2, y: modY + 0.25, w: 0.6, h: 0.6,
      fontSize: 20, align: "center", valign: "middle"
    });

    slide.addText(mod.title, {
      x: rightX + 0.9, y: modY + 0.2, w: 3, h: 0.4,
      fontSize: 14, fontFace: FONTS.title, color: colors.primary, bold: true
    });

    slide.addText(mod.subtitle, {
      x: rightX + 0.9, y: modY + 0.55, w: 3, h: 0.3,
      fontSize: 10, fontFace: FONTS.body, color: colors.accent
    });

    slide.addText(mod.desc, {
      x: rightX + 0.9, y: modY + 0.85, w: 3, h: 0.35,
      fontSize: 11, fontFace: FONTS.body, color: colors.secondary
    });
  });

  // ========== 右下角页码徽章 ==========
  slide.addShape(pres.shapes.OVAL, {
    x: 9.3, y: 5.1, w: 0.4, h: 0.4,
    fill: { color: colors.primary }
  });

  slide.addText("3", {
    x: 9.3, y: 5.1, w: 0.4, h: 0.4,
    fontSize: 12, fontFace: FONTS.english, color: "FFFFFF", bold: true, align: "center", valign: "middle"
  });

  return slide;
}

module.exports = { createSlide, COLORS };
