/**
 * slide-07.js - 订单状态流转
 * 展示订单状态机及状态说明
 */

const PptxGenJS = require("pptxgenjs");

// 配色方案 - Pure Tech Blue
const COLORS = {
  primary: "03045e",   // 深蓝
  secondary: "0077b6", // 中蓝
  accent: "00b4d8",    // 亮蓝
  light: "90e0ef",     // 浅蓝
  bg: "caf0f8",        // 极浅蓝
  white: "FFFFFF",
  dark: "023047",
  gray: "6699a0",
  success: "2ecc71",   // 绿色-完成
  warning: "e74c3c",   // 红色-取消/退款
  orange: "f39c12"     // 橙色-特殊状态
};

// 样式配置 - Soft & Balanced
const FONT_CH = "Microsoft YaHei";
const FONT_EN = "Arial";
const LAYOUT = { width: 10, height: 5.625 };

/**
 * 创建状态节点
 */
function addStatusNode(slide, pres, x, y, w, h, text, bgColor, textColor, borderColor) {
  slide.addShape(pres.shapes.ROUNDED_RECTANGLE, {
    x, y, w, h,
    fill: { color: bgColor },
    line: { color: borderColor, width: 2 },
    rectRadius: 0.12
  });
  slide.addText(text, {
    x, y, w, h,
    fontSize: 10,
    fontFace: FONT_CH,
    color: textColor,
    bold: true,
    align: "center",
    valign: "center",
    margin: 0
  });
}

/**
 * 创建箭头连接线（水平）
 */
function addHorizontalArrow(slide, pres, x, y, w, h, color) {
  slide.addShape(pres.shapes.RIGHT_ARROW, {
    x, y, w, h,
    fill: { color },
    line: { width: 0 }
  });
}

/**
 * 创建箭头连接线（垂直向下）
 */
function addVerticalArrow(slide, pres, x, y, w, h, color) {
  slide.addShape(pres.shapes.DOWN_ARROW, {
    x, y, w, h,
    fill: { color },
    line: { width: 0 }
  });
}

/**
 * 添加页码徽章
 */
function addPageBadge(slide, pres, x, y, pageNum, colors) {
  slide.addShape(pres.shapes.OVAL, {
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
 * 生成幻灯片
 */
function createSlide(pres, theme) {
  const slide = pres.addSlide();

  // 使用theme或默认COLORS
  const colors = theme || COLORS;

  // 背景
  slide.addShape(pres.shapes.RECTANGLE, {
    x: 0, y: 0, w: LAYOUT.width, h: LAYOUT.height,
    fill: { color: colors.bg }
  });

  // 顶部装饰条
  slide.addShape(pres.shapes.RECTANGLE, {
    x: 0, y: 0, w: LAYOUT.width, h: 0.08,
    fill: { color: colors.primary }
  });

  // 标题
  slide.addText("订单状态流转", {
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
  slide.addShape(pres.shapes.RECTANGLE, {
    x: 0.4, y: 0.75, w: 1.2, h: 0.04,
    fill: { color: colors.accent }
  });

  // ========== 状态机流程图 ==========
  const mainY = 1.2;           // 主流程Y位置
  const nodeW = 1.1;
  const nodeH = 0.5;
  const arrowW = 0.4;
  const arrowH = 0.15;
  const startX = 0.5;
  const gap = 0.15;

  // 主流程状态
  const mainStatuses = [
    { text: "待支付", bg: colors.light, text: colors.dark, border: colors.secondary },
    { text: "已支付", bg: colors.light, text: colors.dark, border: colors.secondary },
    { text: "已分配", bg: colors.light, text: colors.dark, border: colors.secondary },
    { text: "已确认", bg: colors.light, text: colors.dark, border: colors.secondary },
    { text: "已完成", bg: colors.success, text: colors.white, border: colors.success }
  ];

  // 绘制主流程
  mainStatuses.forEach((status, index) => {
    const nodeX = startX + index * (nodeW + arrowW + gap);
    const arrowX = nodeX + nodeW + gap * 0.5;

    // 状态节点
    addStatusNode(slide, pres, nodeX, mainY, nodeW, nodeH, status.text, status.bg, status.text, status.border);

    // 箭头（除最后一个）
    if (index < mainStatuses.length - 1) {
      addHorizontalArrow(slide, pres, arrowX, mainY + (nodeH - arrowH) / 2, arrowW, arrowH, colors.secondary);
    }
  });

  // ========== 分支流程 - 已取消 ==========
  const cancelY = mainY + nodeH + 0.35;
  const cancelNodeX = startX + 1 * (nodeW + arrowW + gap) + nodeW * 0.5 - 0.55;
  const cancelW = 0.9;
  const cancelH = 0.4;

  // 已支付到已取消的连接线（向下）
  const vArrow1X = cancelNodeX + cancelW / 2 - 0.1;
  addVerticalArrow(slide, pres, vArrow1X, mainY + nodeH + 0.02, 0.2, 0.32, colors.warning);

  // 已取消节点
  addStatusNode(slide, pres, cancelNodeX, cancelY, cancelW, cancelH, "已取消", colors.warning, colors.white, colors.warning);

  // 已取消标签
  slide.addText("（支付前取消）", {
    x: cancelNodeX + cancelW + 0.08, y: cancelY + 0.05, w: 1.0, h: 0.3,
    fontSize: 8,
    fontFace: FONT_CH,
    color: colors.warning,
    align: "left",
    valign: "middle",
    margin: 0
  });

  // ========== 分支流程 - 已退款 ==========
  const refundY = cancelY;
  const refundNodeX = startX + 3 * (nodeW + arrowW + gap) + nodeW * 0.5 - 0.45;

  // 已确认到已退款的连接线（向下）
  const vArrow2X = refundNodeX + cancelW / 2 - 0.1;
  addVerticalArrow(slide, pres, vArrow2X, mainY + nodeH + 0.02, 0.2, 0.32, colors.orange);

  // 已退款节点
  addStatusNode(slide, pres, refundNodeX, refundY, cancelW, cancelH, "已退款", colors.orange, colors.white, colors.orange);

  // 已退款标签
  slide.addText("（支付后退款）", {
    x: refundNodeX + cancelW + 0.08, y: refundY + 0.05, w: 1.0, h: 0.3,
    fontSize: 8,
    fontFace: FONT_CH,
    color: colors.orange,
    align: "left",
    valign: "middle",
    margin: 0
  });

  // ========== 状态说明面板 ==========
  const descY = 2.3;
  const descH = 2.9;
  const descW = 4.2;

  // 说明面板背景
  slide.addShape(pres.shapes.ROUNDED_RECTANGLE, {
    x: 0.4, y: descY, w: descW, h: descH,
    fill: { color: colors.white, transparency: 50 },
    line: { color: colors.light, width: 1 },
    rectRadius: 0.1
  });

  // 说明面板标题
  slide.addText("状态说明", {
    x: 0.5, y: descY + 0.1, w: descW - 0.2, h: 0.35,
    fontSize: 12,
    fontFace: FONT_CH,
    color: colors.primary,
    bold: true,
    align: "center",
    valign: "middle",
    margin: 0
  });

  // 状态说明数据
  const statusDescriptions = [
    { status: "待支付", desc: "用户创建订单，未完成支付", color: colors.secondary },
    { status: "已支付", desc: "支付成功，等待平台分配", color: colors.secondary },
    { status: "已分配", desc: "平台将订单分配给商户", color: colors.secondary },
    { status: "已确认", desc: "技师确认接单", color: colors.secondary },
    { status: "已完成", desc: "技师扫码核销，服务完成", color: colors.success },
    { status: "已取消", desc: "支付前取消（自动）", color: colors.warning },
    { status: "已退款", desc: "支付后退款", color: colors.orange }
  ];

  statusDescriptions.forEach((item, index) => {
    const itemY = descY + 0.5 + index * 0.33;

    // 状态色块
    slide.addShape(pres.shapes.ROUNDED_RECTANGLE, {
      x: 0.55, y: itemY, w: 0.65, h: 0.25,
      fill: { color: item.color },
      line: { width: 0 },
      rectRadius: 0.06
    });

    // 状态名称
    slide.addText(item.status, {
      x: 0.55, y: itemY, w: 0.65, h: 0.25,
      fontSize: 8,
      fontFace: FONT_CH,
      color: colors.white,
      bold: true,
      align: "center",
      valign: "center",
      margin: 0
    });

    // 状态描述
    slide.addText(item.desc, {
      x: 1.3, y: itemY, w: 3.1, h: 0.25,
      fontSize: 9,
      fontFace: FONT_CH,
      color: colors.dark,
      align: "left",
      valign: "middle",
      margin: 0
    });
  });

  // ========== 右侧状态机图示 ==========
  const diagramX = 4.9;
  const diagramY = 2.3;
  const diagramW = 4.7;
  const diagramH = 2.9;

  // 图示背景
  slide.addShape(pres.shapes.ROUNDED_RECTANGLE, {
    x: diagramX, y: diagramY, w: diagramW, h: diagramH,
    fill: { color: colors.white, transparency: 50 },
    line: { color: colors.light, width: 1 },
    rectRadius: 0.1
  });

  // 图示标题
  slide.addText("状态机示意", {
    x: diagramX, y: diagramY + 0.1, w: diagramW, h: 0.35,
    fontSize: 12,
    fontFace: FONT_CH,
    color: colors.primary,
    bold: true,
    align: "center",
    valign: "middle",
    margin: 0
  });

  // 状态机图示内容
  const machineY = diagramY + 0.55;

  // 上排：正常流程
  const machineNodeW = 0.85;
  const machineNodeH = 0.38;
  const machineGapX = 0.22;
  const machineStartX = diagramX + 0.2;

  const machineFlows = ["待支付", "已支付", "已分配", "已确认", "已完成"];
  machineFlows.forEach((text, index) => {
    const nodeX = machineStartX + index * (machineNodeW + machineGapX);
    let bgColor = colors.light;
    let textColor = colors.dark;
    if (text === "已完成") {
      bgColor = colors.success;
      textColor = colors.white;
    }
    slide.addShape(pres.shapes.ROUNDED_RECTANGLE, {
      x: nodeX, y: machineY, w: machineNodeW, h: machineNodeH,
      fill: { color: bgColor },
      line: { color: colors.secondary, width: 1 },
      rectRadius: 0.08
    });
    slide.addText(text, {
      x: nodeX, y: machineY, w: machineNodeW, h: machineNodeH,
      fontSize: 8,
      fontFace: FONT_CH,
      color: textColor,
      bold: true,
      align: "center",
      valign: "center",
      margin: 0
    });

    // 箭头
    if (index < machineFlows.length - 1) {
      const arrowX = nodeX + machineNodeW + 0.02;
      slide.addShape(pres.shapes.RIGHT_ARROW, {
        x: arrowX, y: machineY + (machineNodeH - 0.12) / 2, w: 0.18, h: 0.12,
        fill: { color: colors.secondary },
        line: { width: 0 }
      });
    }
  });

  // 分支箭头向下
  const branchY1 = machineY + machineNodeH + 0.08;
  const branchArrowW = 0.12;

  // 已支付向下箭头位置
  const payArrowX = machineStartX + 1 * (machineNodeW + machineGapX) + machineNodeW / 2 - 0.06;
  slide.addShape(pres.shapes.DOWN_ARROW, {
    x: payArrowX, y: branchY1 - 0.02, w: branchArrowW, h: 0.2,
    fill: { color: colors.warning },
    line: { width: 0 }
  });

  // 已取消节点
  const cancelBoxX = machineStartX + 1 * (machineNodeW + machineGapX) + machineNodeW / 2 - 0.35;
  slide.addShape(pres.shapes.ROUNDED_RECTANGLE, {
    x: cancelBoxX, y: branchY1 + 0.22, w: 0.7, h: 0.32,
    fill: { color: colors.warning },
    line: { width: 0 },
    rectRadius: 0.06
  });
  slide.addText("已取消", {
    x: cancelBoxX, y: branchY1 + 0.22, w: 0.7, h: 0.32,
    fontSize: 7,
    fontFace: FONT_CH,
    color: colors.white,
    bold: true,
    align: "center",
    valign: "center",
    margin: 0
  });

  // 已确认向下箭头位置
  const confirmArrowX = machineStartX + 3 * (machineNodeW + machineGapX) + machineNodeW / 2 - 0.06;
  slide.addShape(pres.shapes.DOWN_ARROW, {
    x: confirmArrowX, y: branchY1 - 0.02, w: branchArrowW, h: 0.2,
    fill: { color: colors.orange },
    line: { width: 0 }
  });

  // 已退款节点
  const refundBoxX = machineStartX + 3 * (machineNodeW + machineGapX) + machineNodeW / 2 - 0.35;
  slide.addShape(pres.shapes.ROUNDED_RECTANGLE, {
    x: refundBoxX, y: branchY1 + 0.22, w: 0.7, h: 0.32,
    fill: { color: colors.orange },
    line: { width: 0 },
    rectRadius: 0.06
  });
  slide.addText("已退款", {
    x: refundBoxX, y: branchY1 + 0.22, w: 0.7, h: 0.32,
    fontSize: 7,
    fontFace: FONT_CH,
    color: colors.white,
    bold: true,
    align: "center",
    valign: "center",
    margin: 0
  });

  // 流程说明文字
  const noteY = branchY1 + 0.7;
  slide.addText("正常流程：待支付 → 已支付 → 已分配 → 已确认 → 已完成", {
    x: diagramX + 0.15, y: noteY, w: diagramW - 0.3, h: 0.28,
    fontSize: 8,
    fontFace: FONT_CH,
    color: colors.dark,
    align: "left",
    valign: "middle",
    margin: 0
  });

  slide.addText("分支流程1：已支付 → 已取消（支付前自动取消）", {
    x: diagramX + 0.15, y: noteY + 0.32, w: diagramW - 0.3, h: 0.28,
    fontSize: 8,
    fontFace: FONT_CH,
    color: colors.warning,
    align: "left",
    valign: "middle",
    margin: 0
  });

  slide.addText("分支流程2：已确认 → 已退款（支付后退款）", {
    x: diagramX + 0.15, y: noteY + 0.64, w: diagramW - 0.3, h: 0.28,
    fontSize: 8,
    fontFace: FONT_CH,
    color: colors.orange,
    align: "left",
    valign: "middle",
    margin: 0
  });

  // ========== 页码徽章 ==========
  addPageBadge(slide, pres, 9.3, 5.1, "7", colors);

  return slide;
}

// 导出生成函数
module.exports = { createSlide, COLORS, LAYOUT };
