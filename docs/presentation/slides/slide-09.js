/**
 * slide-09.js - 分销佣金机制
 * 展示分销流程、佣金状态机及退款关系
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
 * 创建分销流程节点
 */
function addFlowNode(slide, x, y, w, h, text, bgColor, textColor, fontSize, stepNum, colors) {
  // 步骤编号圆形
  slide.addShape("ellipse", {
    x: x - 0.15, y: y - 0.15, w: 0.3, h: 0.3,
    fill: { color: colors.secondary },
    line: { width: 0 }
  });
  slide.addText(stepNum, {
    x: x - 0.15, y: y - 0.15, w: 0.3, h: 0.3,
    fontSize: 10,
    fontFace: FONT_EN,
    color: colors.white,
    bold: true,
    align: "center",
    valign: "center",
    margin: 0
  });

  // 节点主体
  slide.addShape("roundRect", {
    x, y, w, h,
    fill: { color: bgColor },
    line: { color: colors.secondary, width: 1.5 },
    rectRadius: 0.1
  });
  slide.addText(text, {
    x, y, w, h,
    fontSize: fontSize || 9,
    fontFace: FONT_CH,
    color: textColor || colors.dark,
    align: "center",
    valign: "center",
    margin: 0
  });
}

/**
 * 创建箭头连接线
 */
function addArrow(slide, x, y, w, h, color) {
  slide.addShape("rightArrow", {
    x, y, w, h,
    fill: { color },
    line: { width: 0 }
  });
}

/**
 * 创建状态框
 */
function addStateBox(slide, x, y, w, h, text, bgColor, textColor, colors) {
  slide.addShape("roundRect", {
    x, y, w, h,
    fill: { color: bgColor },
    line: { color: colors.secondary, width: 1 },
    rectRadius: 0.08
  });
  slide.addText(text, {
    x, y, w, h,
    fontSize: 10,
    fontFace: FONT_CH,
    color: textColor || colors.dark,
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
  // 配色方案 - 支持 theme 覆盖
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
  slide.addText("分销佣金机制", {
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

  // ========== 分销流程区域 ==========
  const flowStartY = 1.0;
  const flowLabelY = flowStartY + 0.05;

  // 流程标签
  slide.addShape("roundRect", {
    x: 0.4, y: flowLabelY, w: 0.9, h: 0.26,
    fill: { color: colors.primary },
    line: { width: 0 },
    rectRadius: 0.08
  });
  slide.addText("分销流程", {
    x: 0.4, y: flowLabelY, w: 0.9, h: 0.26,
    fontSize: 10,
    fontFace: FONT_CH,
    color: colors.white,
    bold: true,
    align: "center",
    valign: "center",
    margin: 0
  });

  // A -> B 关系说明
  slide.addShape("roundRect", {
    x: 1.5, y: flowLabelY, w: 3.6, h: 0.26,
    fill: { color: colors.white, transparency: 50 },
    line: { color: colors.light, width: 1 },
    rectRadius: 0.08
  });
  slide.addText("A（分销者）分享链接 → B（被邀请用户）注册绑定", {
    x: 1.5, y: flowLabelY, w: 3.6, h: 0.26,
    fontSize: 8,
    fontFace: FONT_CH,
    color: colors.dark,
    align: "center",
    valign: "center",
    margin: 0
  });

  // 流程节点配置
  const flowSteps = [
    { text: "推荐绑定", desc: "A分享邀请链接\nB通过链接注册" },
    { text: "消费产生", desc: "B选择服务\n完成消费核销" },
    { text: "佣金计算", desc: "系统计算佣金\n固定比例如5元/100元" },
    { text: "佣金释放", desc: "PENDING\n→ RELEASED" },
    { text: "提现申请", desc: "A申请提现" },
    { text: "打款到账", desc: "平台审核\n打款至微信零钱" }
  ];

  const nodeW = 1.2;
  const nodeH = 0.55;
  const nodeStartX = 0.5;
  const nodeY = flowStartY + 0.45;
  const arrowW = 0.22;
  const arrowH = 0.12;
  const gap = 0.08;

  flowSteps.forEach((step, index) => {
    const nodeX = nodeStartX + index * (nodeW + arrowW + gap);

    // 节点
    addFlowNode(slide, nodeX, nodeY, nodeW, nodeH, step.text, colors.light, colors.primary, 9, index + 1, colors);

    // 箭头（除最后一个）
    if (index < flowSteps.length - 1) {
      const arrowX = nodeX + nodeW + gap * 0.5;
      const arrowY = nodeY + (nodeH - arrowH) / 2;
      addArrow(slide, arrowX, arrowY, arrowW, arrowH, colors.accent);
    }
  });

  // 底部描述说明
  const descY = nodeY + nodeH + 0.15;
  flowSteps.forEach((step, index) => {
    const nodeX = nodeStartX + index * (nodeW + arrowW + gap);
    slide.addText(step.desc, {
      x: nodeX, y: descY, w: nodeW, h: 0.45,
      fontSize: 7,
      fontFace: FONT_CH,
      color: colors.gray,
      align: "center",
      valign: "top",
      margin: 0
    });
  });

  // ========== 佣金状态机区域 ==========
  const stateY = descY + 0.55;

  // 状态机标签
  slide.addShape("roundRect", {
    x: 0.4, y: stateY, w: 1.2, h: 0.26,
    fill: { color: colors.secondary },
    line: { width: 0 },
    rectRadius: 0.08
  });
  slide.addText("佣金状态机", {
    x: 0.4, y: stateY, w: 1.2, h: 0.26,
    fontSize: 10,
    fontFace: FONT_CH,
    color: colors.white,
    bold: true,
    align: "center",
    valign: "center",
    margin: 0
  });

  // 状态节点
  const stateBoxW = 1.4;
  const stateBoxH = 0.35;
  const stateStartX = 1.8;
  const stateY2 = stateY + 0.02;
  const stateArrowW = 0.6;
  const stateArrowH = 0.1;

  const states = [
    { text: "PENDING\n待释放", bgColor: "fff3cd", textColor: "856404" },
    { text: "RELEASED\n已释放", bgColor: "d4edda", textColor: "155724" },
    { text: "已提现", bgColor: "cce5ff", textColor: "004085" }
  ];

  states.forEach((state, index) => {
    const stateX = stateStartX + index * (stateBoxW + stateArrowW + 0.1);

    // 状态框
    addStateBox(slide, stateX, stateY2, stateBoxW, stateBoxH, state.text, state.bgColor, state.textColor, colors);

    // 箭头（除最后一个）
    if (index < states.length - 1) {
      const arrowX = stateX + stateBoxW + 0.05;
      const arrowY = stateY2 + (stateBoxH - stateArrowH) / 2;
      slide.addShape("rightArrow", {
        x: arrowX, y: arrowY, w: stateArrowW, h: stateArrowH,
        fill: { color: colors.accent },
        line: { width: 0 }
      });
    }
  });

  // ========== 退款与佣金关系区域 ==========
  const refundY = stateY + 0.55;

  // 退款关系标签
  slide.addShape("roundRect", {
    x: 0.4, y: refundY, w: 1.2, h: 0.26,
    fill: { color: colors.accent },
    line: { width: 0 },
    rectRadius: 0.08
  });
  slide.addText("退款与佣金", {
    x: 0.4, y: refundY, w: 1.2, h: 0.26,
    fontSize: 10,
    fontFace: FONT_CH,
    color: colors.white,
    bold: true,
    align: "center",
    valign: "center",
    margin: 0
  });

  // 退款场景1：未核销退款
  const refund1X = 1.8;
  const refund1Y = refundY - 0.02;
  const refundBoxW = 3.2;
  const refundBoxH = 0.6;

  slide.addShape("roundRect", {
    x: refund1X, y: refund1Y, w: refundBoxW, h: refundBoxH,
    fill: { color: colors.white },
    line: { color: colors.light, width: 1 },
    rectRadius: 0.08
  });

  // 场景1图标
  slide.addShape("ellipse", {
    x: refund1X + 0.1, y: refund1Y + 0.15, w: 0.3, h: 0.3,
    fill: { color: "fff3cd" },
    line: { color: "856404", width: 1 }
  });
  slide.addText("1", {
    x: refund1X + 0.1, y: refund1Y + 0.15, w: 0.3, h: 0.3,
    fontSize: 10,
    fontFace: FONT_EN,
    color: "856404",
    bold: true,
    align: "center",
    valign: "center",
    margin: 0
  });

  slide.addText("订单未核销退款", {
    x: refund1X + 0.5, y: refund1Y + 0.05, w: 2.5, h: 0.25,
    fontSize: 9,
    fontFace: FONT_CH,
    color: colors.dark,
    bold: true,
    align: "left",
    valign: "middle",
    margin: 0
  });
  slide.addText("佣金不发放，保持 PENDING 状态", {
    x: refund1X + 0.5, y: refund1Y + 0.3, w: 2.6, h: 0.25,
    fontSize: 8,
    fontFace: FONT_CH,
    color: colors.gray,
    align: "left",
    valign: "middle",
    margin: 0
  });

  // 退款场景2：已核销退款
  const refund2X = refund1X + refundBoxW + 0.2;

  slide.addShape("roundRect", {
    x: refund2X, y: refund1Y, w: refundBoxW, h: refundBoxH,
    fill: { color: colors.white },
    line: { color: colors.light, width: 1 },
    rectRadius: 0.08
  });

  // 场景2图标
  slide.addShape("ellipse", {
    x: refund2X + 0.1, y: refund1Y + 0.15, w: 0.3, h: 0.3,
    fill: { color: "cce5ff" },
    line: { color: "004085", width: 1 }
  });
  slide.addText("2", {
    x: refund2X + 0.1, y: refund1Y + 0.15, w: 0.3, h: 0.3,
    fontSize: 10,
    fontFace: FONT_EN,
    color: "004085",
    bold: true,
    align: "center",
    valign: "center",
    margin: 0
  });

  slide.addText("订单已核销退款", {
    x: refund2X + 0.5, y: refund1Y + 0.05, w: 2.5, h: 0.25,
    fontSize: 9,
    fontFace: FONT_CH,
    color: colors.dark,
    bold: true,
    align: "left",
    valign: "middle",
    margin: 0
  });
  slide.addText("不支持退款", {
    x: refund2X + 0.5, y: refund1Y + 0.3, w: 2.6, h: 0.25,
    fontSize: 8,
    fontFace: FONT_CH,
    color: "c9302c",
    bold: true,
    align: "left",
    valign: "middle",
    margin: 0
  });

  // ========== 右侧示例说明 ==========
  const exampleX = 6.8;
  const exampleY = 1.0;
  const exampleW = 2.8;
  const exampleH = 2.4;

  // 示例背景
  slide.addShape("roundRect", {
    x: exampleX, y: exampleY, w: exampleW, h: exampleH,
    fill: { color: colors.white, transparency: 60 },
    line: { color: colors.light, width: 1 },
    rectRadius: 0.1
  });

  // 示例标题
  slide.addShape("roundRect", {
    x: exampleX + 0.15, y: exampleY + 0.1, w: 1.0, h: 0.26,
    fill: { color: colors.primary },
    line: { width: 0 },
    rectRadius: 0.06
  });
  slide.addText("示例", {
    x: exampleX + 0.15, y: exampleY + 0.1, w: 1.0, h: 0.26,
    fontSize: 10,
    fontFace: FONT_CH,
    color: colors.white,
    bold: true,
    align: "center",
    valign: "center",
    margin: 0
  });

  // 示例内容
  const exampleItems = [
    { label: "佣金比例", value: "5元 / 100元订单" },
    { label: "结算周期", value: "T+N（N可配置）" },
    { label: "最低提现金额", value: "10元" },
    { label: "到账方式", value: "微信零钱" }
  ];

  exampleItems.forEach((item, index) => {
    const itemY = exampleY + 0.5 + index * 0.45;

    // 标签
    slide.addText(item.label + "：", {
      x: exampleX + 0.2, y: itemY, w: 1.1, h: 0.35,
      fontSize: 9,
      fontFace: FONT_CH,
      color: colors.secondary,
      bold: true,
      align: "left",
      valign: "middle",
      margin: 0
    });

    // 值
    slide.addText(item.value, {
      x: exampleX + 1.3, y: itemY, w: 1.3, h: 0.35,
      fontSize: 9,
      fontFace: FONT_CH,
      color: colors.dark,
      align: "left",
      valign: "middle",
      margin: 0
    });
  });

  // 分隔线
  slide.addShape("rect", {
    x: exampleX + 0.2, y: exampleY + 2.0, w: 2.4, h: 0.015,
    fill: { color: colors.light },
    line: { width: 0 }
  });

  // 注意事项
  slide.addText("注意：", {
    x: exampleX + 0.2, y: exampleY + 2.1, w: 2.4, h: 0.25,
    fontSize: 8,
    fontFace: FONT_CH,
    color: colors.secondary,
    bold: true,
    align: "left",
    valign: "middle",
    margin: 0
  });
  slide.addText("核销后不支持退款\n保障分销者权益", {
    x: exampleX + 0.2, y: exampleY + 2.3, w: 2.4, h: 0.35,
    fontSize: 8,
    fontFace: FONT_CH,
    color: colors.gray,
    align: "left",
    valign: "top",
    margin: 0
  });

  // ========== 底部流程总览 ==========
  const bottomY = 4.65;

  // 底部背景
  slide.addShape("roundRect", {
    x: 0.4, y: bottomY, w: 6.2, h: 0.55,
    fill: { color: colors.white, transparency: 50 },
    line: { color: colors.light, width: 1 },
    rectRadius: 0.08
  });

  // 底部说明
  slide.addText("分销链路：", {
    x: 0.5, y: bottomY + 0.05, w: 0.9, h: 0.45,
    fontSize: 9,
    fontFace: FONT_CH,
    color: colors.secondary,
    bold: true,
    align: "left",
    valign: "middle",
    margin: 0
  });

  const flowPath = "A分享链接 → B注册绑定 → B消费核销 → 佣金计算 → 佣金释放 → A提现 → 到账";
  slide.addText(flowPath, {
    x: 1.4, y: bottomY + 0.05, w: 5.0, h: 0.45,
    fontSize: 9,
    fontFace: FONT_CH,
    color: colors.dark,
    align: "left",
    valign: "middle",
    margin: 0
  });

  // ========== 页码徽章 ==========
  addPageBadge(slide, 9.3, 5.1, "9", colors);

  return slide;
}

// 导出生成函数
module.exports = { createSlide, LAYOUT };
