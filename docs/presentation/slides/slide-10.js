/**
 * slide-10.js - 商户结算机制
 * 展示结算流程、T+N结算说明及示例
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
  gray: "6699a0"
};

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
 * 创建流程节点（垂直布局）
 */
function addVerticalFlowNode(slide, x, y, w, h, text, bgColor, textColor, stepNum, colors) {
  // 圆形步骤编号
  slide.addShape("ellipse", {
    x: x + 0.05, y: y + 0.05, w: 0.32, h: 0.32,
    fill: { color: colors.secondary },
    line: { width: 0 }
  });
  slide.addText(stepNum, {
    x: x + 0.05, y: y + 0.05, w: 0.32, h: 0.32,
    fontSize: 11,
    fontFace: FONT_EN,
    color: colors.white,
    bold: true,
    align: "center",
    valign: "center",
    margin: 0
  });

  // 节点背景
  slide.addShape("roundRect", {
    x: x + 0.42, y, w: w - 0.42, h,
    fill: { color: bgColor },
    line: { color: colors.secondary, width: 1 },
    rectRadius: 0.1
  });

  // 节点文字
  slide.addText(text, {
    x: x + 0.5, y, w: w - 0.55, h,
    fontSize: 9,
    fontFace: FONT_CH,
    color: textColor || colors.dark,
    align: "left",
    valign: "center",
    margin: 0
  });
}

/**
 * 创建连接箭头
 */
function addConnectorArrow(slide, x, y, h, colors) {
  const arrowW = 0.08;
  const arrowH = 0.15;
  const centerX = x + 0.21;

  // 垂直连接线
  slide.addShape("rect", {
    x: centerX - arrowW/2, y: y, w: arrowW, h: h - arrowH,
    fill: { color: colors.light },
    line: { width: 0 }
  });

  // 向下箭头
  slide.addShape("downArrow", {
    x: centerX - arrowW, y: y + h - arrowH, w: arrowW * 2, h: arrowH,
    fill: { color: colors.accent },
    line: { width: 0 }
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
  slide.addText("商户结算机制", {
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

  // ========== 左侧：结算流程 ==========
  const flowX = 0.4;
  const flowY = 1.0;
  const flowW = 4.6;
  const nodeH = 0.45;
  const nodeGap = 0.18;

  // 流程标题
  slide.addText("结算流程", {
    x: flowX, y: flowY, w: flowW, h: 0.35,
    fontSize: 13,
    fontFace: FONT_CH,
    color: colors.secondary,
    bold: true,
    align: "left",
    valign: "middle",
    margin: 0
  });

  // 流程数据
  const flowSteps = [
    { text: "订单核销 - 用户到店，技师扫码核销订单", color: colors.light },
    { text: "结算单生成 - 订单核销后第N天自动生成结算单", color: "b8e0f0" },
    { text: "商户提现 - 商户发起提现申请", color: colors.light },
    { text: "平台审核 - 平台运营方审核提现申请", color: "b8e0f0" },
    { text: "打款到账 - 执行微信打款，结算完成", color: colors.light }
  ];

  flowSteps.forEach((step, index) => {
    const y = flowY + 0.4 + index * (nodeH + nodeGap);
    addVerticalFlowNode(slide, flowX, y, flowW, nodeH, step.text, step.color, colors.dark, String(index + 1), colors);

    // 添加连接箭头（除最后一个）
    if (index < flowSteps.length - 1) {
      addConnectorArrow(slide, flowX, y + nodeH, nodeGap, colors);
    }
  });

  // ========== 右侧上方：T+N结算说明 ==========
  const rightX = 5.2;
  const tnY = 1.0;
  const tnW = 4.4;
  const tnH = 1.7;

  // T+N结算说明卡片
  slide.addShape("roundRect", {
    x: rightX, y: tnY, w: tnW, h: tnH,
    fill: { color: colors.white, transparency: 40 },
    line: { color: colors.light, width: 1 },
    rectRadius: 0.1
  });

  // 卡片标题
  slide.addShape("roundRect", {
    x: rightX + 0.15, y: tnY + 0.12, w: 1.3, h: 0.28,
    fill: { color: colors.secondary },
    line: { width: 0 },
    rectRadius: 0.08
  });
  slide.addText("T+N结算说明", {
    x: rightX + 0.15, y: tnY + 0.12, w: 1.3, h: 0.28,
    fontSize: 9,
    fontFace: FONT_CH,
    color: colors.white,
    bold: true,
    align: "center",
    valign: "center",
    margin: 0
  });

  // T+N说明内容
  const tnItems = [
    "订单核销后第N天生成结算单（N可配置）",
    "商户发起提现 → 平台审核 → 微信零钱到账",
    "商户实收 = 订单金额 × (1 - 平台抽佣比例)"
  ];

  tnItems.forEach((item, index) => {
    const itemY = tnY + 0.5 + index * 0.38;

    // 圆点
    slide.addShape("ellipse", {
      x: rightX + 0.2, y: itemY + 0.08, w: 0.1, h: 0.1,
      fill: { color: colors.accent },
      line: { width: 0 }
    });

    // 文字
    slide.addText(item, {
      x: rightX + 0.4, y: itemY, w: tnW - 0.55, h: 0.35,
      fontSize: 9,
      fontFace: FONT_CH,
      color: colors.dark,
      align: "left",
      valign: "middle",
      margin: 0
    });
  });

  // ========== 右侧下方：示例 ==========
  const exampleY = 2.85;
  const exampleH = 2.2;

  // 示例卡片
  slide.addShape("roundRect", {
    x: rightX, y: exampleY, w: tnW, h: exampleH,
    fill: { color: colors.white, transparency: 30 },
    line: { color: colors.accent, width: 1.5 },
    rectRadius: 0.1
  });

  // 示例标题
  slide.addShape("roundRect", {
    x: rightX + 0.15, y: exampleY + 0.12, w: 1.5, h: 0.28,
    fill: { color: colors.accent },
    line: { width: 0 },
    rectRadius: 0.08
  });
  slide.addText("示例（用户支付100元）", {
    x: rightX + 0.15, y: exampleY + 0.12, w: 1.5, h: 0.28,
    fontSize: 9,
    fontFace: FONT_CH,
    color: colors.white,
    bold: true,
    align: "center",
    valign: "center",
    margin: 0
  });

  // 示例数据
  const exampleData = [
    { label: "平台抽佣", value: "20%", color: colors.secondary },
    { label: "商户实收", value: "75元", color: colors.primary, note: "预留5元作为分销佣金" },
    { label: "T+N天后", value: "结算到账", color: colors.accent }
  ];

  exampleData.forEach((item, index) => {
    const itemY = exampleY + 0.55 + index * 0.5;

    // 标签
    slide.addText(item.label, {
      x: rightX + 0.2, y: itemY, w: 1.0, h: 0.4,
      fontSize: 10,
      fontFace: FONT_CH,
      color: colors.dark,
      align: "left",
      valign: "middle",
      margin: 0
    });

    // 数值
    slide.addShape("roundRect", {
      x: rightX + 1.25, y: itemY + 0.02, w: 0.9, h: 0.35,
      fill: { color: item.color },
      line: { width: 0 },
      rectRadius: 0.06
    });
    slide.addText(item.value, {
      x: rightX + 1.25, y: itemY + 0.02, w: 0.9, h: 0.35,
      fontSize: 11,
      fontFace: FONT_CH,
      color: colors.white,
      bold: true,
      align: "center",
      valign: "center",
      margin: 0
    });

    // 备注
    if (item.note) {
      slide.addText(item.note, {
        x: rightX + 2.25, y: itemY + 0.02, w: 1.9, h: 0.35,
        fontSize: 8,
        fontFace: FONT_CH,
        color: colors.gray,
        align: "left",
        valign: "center",
        margin: 0
      });
    }
  });

  // ========== 底部总结 ==========
  const bottomY = 5.15;

  // 底部背景
  slide.addShape("roundRect", {
    x: 0.4, y: bottomY, w: 8.6, h: 0.35,
    fill: { color: colors.primary, transparency: 90 },
    line: { color: colors.light, width: 1 },
    rectRadius: 0.06
  });

  // 总结文字
  slide.addText("核心要点：订单核销 → 第N天生成结算单 → 商户提现 → 平台审核 → 微信打款到账", {
    x: 0.5, y: bottomY, w: 8.4, h: 0.35,
    fontSize: 9,
    fontFace: FONT_CH,
    color: colors.primary,
    align: "left",
    valign: "middle",
    margin: 0
  });

  // ========== 页码徽章 ==========
  addPageBadge(slide, 9.3, 5.1, "10", colors);

  return slide;
}

// 导出生成函数
module.exports = { createSlide, COLORS, LAYOUT };
