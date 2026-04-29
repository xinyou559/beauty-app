/**
 * slide-12.js - 结束页/下一步计划
 * 展示当前状态、开发计划和结束语
 */

/**
 * 添加页码徽章
 */
function addPageBadge(slide, x, y, pageNum, colors, pres) {
  slide.addShape(pres.ShapeType.ellipse, {
    x, y, w: 0.4, h: 0.4,
    fill: { color: colors.secondary },
    line: { width: 0 }
  });
  slide.addText(pageNum, {
    x, y, w: 0.4, h: 0.4,
    fontSize: 12,
    fontFace: "Arial",
    color: colors.white,
    bold: true,
    align: "center",
    valign: "center",
    margin: 0
  });
}

/**
 * 添加状态项
 */
function addStatusItem(slide, x, y, text, isComplete, colors, pres) {
  // 状态图标圆圈
  slide.addShape(pres.ShapeType.ellipse, {
    x, y, w: 0.22, h: 0.22,
    fill: { color: isComplete ? colors.accent : colors.gray },
    line: { width: 0 }
  });

  // 对勾或空心圆
  if (isComplete) {
    slide.addText("✓", {
      x, y, w: 0.22, h: 0.22,
      fontSize: 10,
      fontFace: "Arial",
      color: colors.white,
      bold: true,
      align: "center",
      valign: "center",
      margin: 0
    });
  }

  // 状态文字
  slide.addText(text, {
    x: x + 0.32, y: y, w: 3.8, h: 0.22,
    fontSize: 12,
    fontFace: "Microsoft YaHei",
    color: colors.dark,
    align: "left",
    valign: "center",
    margin: 0
  });
}

/**
 * 添加计划步骤项
 */
function addPlanStepItem(slide, x, y, stepNum, stepText, isHighlight, colors, pres) {
  const bgColor = isHighlight ? colors.accent : colors.light;
  const textColor = isHighlight ? colors.white : colors.dark;

  // 步骤编号圆圈
  slide.addShape(pres.ShapeType.ellipse, {
    x, y, w: 0.26, h: 0.26,
    fill: { color: bgColor },
    line: { width: 0 }
  });
  slide.addText(stepNum, {
    x, y, w: 0.26, h: 0.26,
    fontSize: 10,
    fontFace: "Arial",
    color: textColor,
    bold: true,
    align: "center",
    valign: "center",
    margin: 0
  });

  // 步骤文字
  slide.addText(stepText, {
    x: x + 0.36, y: y, w: 3.8, h: 0.26,
    fontSize: 12,
    fontFace: "Microsoft YaHei",
    color: textColor,
    align: "left",
    valign: "center",
    margin: 0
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

  const LAYOUT = { width: 10, height: 5.625 };

  const slide = pres.addSlide();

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
  slide.addText("下一步计划", {
    x: 0.4, y: 0.25, w: 9.2, h: 0.5,
    fontSize: 24,
    fontFace: "Microsoft YaHei",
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

  // ========== 上半部分：当前状态 + 开发计划 ==========
  const cardY = 1.0;
  const cardH = 2.3;
  const leftCardX = 0.4;
  const leftCardW = 4.3;
  const rightCardX = 5.3;
  const rightCardW = 4.3;

  // ========== 左侧卡片：当前状态 ==========
  // 卡片背景
  slide.addShape(pres.shapes.ROUNDED_RECTANGLE, {
    x: leftCardX, y: cardY, w: leftCardW, h: cardH,
    fill: { color: colors.white, transparency: 50 },
    line: { color: colors.light, width: 1.5 },
    rectRadius: 0.12
  });

  // 标题栏
  slide.addShape(pres.shapes.ROUNDED_RECTANGLE, {
    x: leftCardX, y: cardY, w: leftCardW, h: 0.5,
    fill: { color: colors.primary },
    line: { width: 0 },
    rectRadius: 0.12
  });
  slide.addShape(pres.shapes.RECTANGLE, {
    x: leftCardX, y: cardY + 0.3, w: leftCardW, h: 0.2,
    fill: { color: colors.primary },
    line: { width: 0 }
  });

  slide.addText("当前状态", {
    x: leftCardX, y: cardY + 0.05, w: leftCardW, h: 0.4,
    fontSize: 14,
    fontFace: "Microsoft YaHei",
    color: colors.white,
    bold: true,
    align: "center",
    valign: "middle",
    margin: 0
  });

  // 状态列表
  const statusItems = [
    { text: "PRD文档已完成", isComplete: true },
    { text: "核心业务流程已确认", isComplete: true },
    { text: "源码尚未初始化", isComplete: false }
  ];

  statusItems.forEach((item, index) => {
    addStatusItem(slide, leftCardX + 0.3, cardY + 0.7 + index * 0.5, item.text, item.isComplete, colors, pres);
  });

  // ========== 右侧卡片：开发计划 ==========
  // 卡片背景
  slide.addShape(pres.shapes.ROUNDED_RECTANGLE, {
    x: rightCardX, y: cardY, w: rightCardW, h: cardH,
    fill: { color: colors.white, transparency: 50 },
    line: { color: colors.light, width: 1.5 },
    rectRadius: 0.12
  });

  // 标题栏
  slide.addShape(pres.shapes.ROUNDED_RECTANGLE, {
    x: rightCardX, y: cardY, w: rightCardW, h: 0.5,
    fill: { color: colors.secondary },
    line: { width: 0 },
    rectRadius: 0.12
  });
  slide.addShape(pres.shapes.RECTANGLE, {
    x: rightCardX, y: cardY + 0.3, w: rightCardW, h: 0.2,
    fill: { color: colors.secondary },
    line: { width: 0 }
  });

  slide.addText("开发计划", {
    x: rightCardX, y: cardY + 0.05, w: rightCardW, h: 0.4,
    fontSize: 14,
    fontFace: "Microsoft YaHei",
    color: colors.white,
    bold: true,
    align: "center",
    valign: "middle",
    margin: 0
  });

  // 计划步骤
  const planSteps = [
    { num: "1", text: "技术选型与项目初始化", highlight: true },
    { num: "2", text: "核心数据模型设计", highlight: false },
    { num: "3", text: "API接口定义", highlight: false },
    { num: "4", text: "小程序端开发", highlight: false },
    { num: "5", text: "后台管理端开发", highlight: false },
    { num: "6", text: "测试与部署", highlight: false }
  ];

  planSteps.forEach((step, index) => {
    const row = Math.floor(index / 2);
    const col = index % 2;
    const itemX = rightCardX + 0.25 + col * 2.1;
    const itemY = cardY + 0.65 + row * 0.4;
    addPlanStepItem(slide, itemX, itemY, step.num, step.text, step.highlight, colors, pres);
  });

  // ========== 预计周期 ==========
  slide.addText("预计周期：X周（根据实际情况填写）", {
    x: 0.4, y: 3.5, w: 9.2, h: 0.35,
    fontSize: 13,
    fontFace: "Microsoft YaHei",
    color: colors.secondary,
    bold: true,
    align: "center",
    valign: "middle",
    margin: 0
  });

  // ========== 下半部分：结束语 ==========
  const closingY = 4.1;

  // 装饰分隔线
  slide.addShape(pres.shapes.RECTANGLE, {
    x: 3.5, y: closingY, w: 3, h: 0.02,
    fill: { color: colors.accent }
  });

  // 感谢聆听
  slide.addText("感谢聆听", {
    x: 0.4, y: closingY + 0.2, w: 9.2, h: 0.6,
    fontSize: 28,
    fontFace: "Microsoft YaHei",
    color: colors.primary,
    bold: true,
    align: "center",
    valign: "middle",
    margin: 0
  });

  // 欢迎提问
  slide.addText("欢迎提问", {
    x: 0.4, y: closingY + 0.8, w: 9.2, h: 0.4,
    fontSize: 16,
    fontFace: "Microsoft YaHei",
    color: colors.gray,
    align: "center",
    valign: "middle",
    margin: 0
  });

  // ========== 页码徽章 ==========
  addPageBadge(slide, 9.3, 5.1, "12", colors, pres);

  return slide;
}

// 导出生成函数
module.exports = { createSlide };
