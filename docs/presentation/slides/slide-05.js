/**
 * slide-05.js - 核心业务流程概览
 * 展示主要业务流的流转关系
 */

/**
 * 创建带圆角箭头的连接线
 */
function addArrowShape(slide, pres, x, y, w, h, color) {
  slide.addShape(pres.shapes.RIGHT_ARROW, {
    x, y, w, h,
    fill: { color },
    line: { color, width: 0 }
  });
}

/**
 * 创建流程节点
 */
function addFlowNode(slide, pres, x, y, w, h, text, bgColor, textColor, fontSize) {
  slide.addShape(pres.shapes.ROUNDED_RECTANGLE, {
    x, y, w, h,
    fill: { color: bgColor },
    line: { color: COLORS.secondary, width: 1.5 },
    rectRadius: 0.15
  });
  slide.addText(text, {
    x, y, w, h,
    fontSize: fontSize || 9,
    fontFace: FONT_CH,
    color: textColor || COLORS.dark,
    align: "center",
    valign: "center",
    margin: 0
  });
}

/**
 * 创建阶段标签
 */
function addPhaseLabel(slide, pres, x, y, w, label, color) {
  slide.addShape(pres.shapes.ROUNDED_RECTANGLE, {
    x, y, w, h: 0.28,
    fill: { color },
    line: { width: 0 },
    rectRadius: 0.1
  });
  slide.addText(label, {
    x, y, w, h: 0.28,
    fontSize: 9,
    fontFace: FONT_CH,
    color: COLORS.white,
    bold: true,
    align: "center",
    valign: "center",
    margin: 0
  });
}

/**
 * 添加页码徽章
 */
function addPageBadge(slide, pres, x, y, pageNum) {
  slide.addShape(pres.shapes.OVAL, {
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
  // 配色方案 - 使用 theme 或默认 COLORS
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
  slide.addShape(pres.shapes.RECTANGLE, {
    x: 0, y: 0, w: LAYOUT.width, h: LAYOUT.height,
    fill: { color: COLORS.bg }
  });

  // 顶部装饰条
  slide.addShape(pres.shapes.RECTANGLE, {
    x: 0, y: 0, w: LAYOUT.width, h: 0.08,
    fill: { color: COLORS.primary }
  });

  // 标题
  slide.addText("核心业务流程概览", {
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
  slide.addShape(pres.shapes.RECTANGLE, {
    x: 0.4, y: 0.75, w: 1.2, h: 0.04,
    fill: { color: COLORS.accent }
  });

  // ========== 流程布局配置 ==========
  const startY = 1.05;
  const rowHeight = 1.0;
  const nodeW = 1.35;
  const nodeH = 0.42;
  const arrowW = 0.32;
  const arrowH = 0.18;
  const gapX = 0.18;
  const colStartX = 0.4;

  // 流程数据
  const flows = [
    {
      label: "用户端",
      labelColor: COLORS.primary,
      nodes: ["小程序预约", "支付", "生成订单二维码", "到店扫码核销"],
      nodeColor: COLORS.light,
      textColor: COLORS.primary
    },
    {
      label: "平台端",
      labelColor: COLORS.secondary,
      nodes: ["接收订单", "分配商户", "技师确认", "服务完成"],
      nodeColor: "b8e0f0",
      textColor: COLORS.secondary
    },
    {
      label: "商户端",
      labelColor: COLORS.accent,
      nodes: ["接收分配", "技师排班", "服务执行"],
      nodeColor: "d4f1f9",
      textColor: COLORS.dark
    },
    {
      label: "结算端",
      labelColor: COLORS.gray,
      nodes: ["核销完成", "佣金计算", "T+N结算"],
      nodeColor: "e8f4f8",
      textColor: COLORS.dark
    }
  ];

  flows.forEach((flow, rowIndex) => {
    const y = startY + rowIndex * rowHeight;
    const centerY = y + 0.12;

    // 阶段标签
    const labelX = colStartX;
    const labelW = 0.75;
    addPhaseLabel(slide, pres, labelX, centerY, labelW, flow.label, flow.labelColor);

    // 流程节点起始X
    const nodeStartX = labelX + labelW + gapX;

    // 绘制节点和箭头
    flow.nodes.forEach((nodeText, nodeIndex) => {
      const nodeX = nodeStartX + nodeIndex * (nodeW + arrowW + gapX);

      // 节点
      addFlowNode(slide, pres, nodeX, centerY, nodeW, nodeH, nodeText, flow.nodeColor, flow.textColor, 8);

      // 箭头（除最后一个节点外）
      if (nodeIndex < flow.nodes.length - 1) {
        const arrowX = nodeX + nodeW + gapX * 0.5;
        const arrowY = centerY + (nodeH - arrowH) / 2;
        slide.addShape(pres.shapes.RIGHT_ARROW, {
          x: arrowX, y: arrowY, w: arrowW, h: arrowH,
          fill: { color: flow.labelColor },
          line: { width: 0 }
        });
      }
    });

    // 底部虚线连接（表示跨端流转）
    if (rowIndex < flows.length - 1) {
      const lineY = centerY + nodeH + 0.12;
      slide.addShape(pres.shapes.RECTANGLE, {
        x: colStartX, y: lineY, w: 6.8, h: 0.015,
        fill: { color: COLORS.light },
        line: { width: 0 }
      });
    }
  });

  // ========== 右侧图例说明 ==========
  const legendX = 7.6;
  const legendY = 1.2;
  const legendW = 2.0;
  const legendH = 2.8;

  // 图例背景
  slide.addShape(pres.shapes.ROUNDED_RECTANGLE, {
    x: legendX, y: legendY, w: legendW, h: legendH,
    fill: { color: COLORS.white, transparency: 60 },
    line: { color: COLORS.light, width: 1 },
    rectRadius: 0.1
  });

  // 图例标题
  slide.addText("流程说明", {
    x: legendX, y: legendY + 0.1, w: legendW, h: 0.3,
    fontSize: 11,
    fontFace: FONT_CH,
    color: COLORS.primary,
    bold: true,
    align: "center",
    valign: "middle",
    margin: 0
  });

  // 图例内容
  const legendItems = [
    { color: COLORS.primary, text: "用户端：发起预约与支付" },
    { color: COLORS.secondary, text: "平台端：订单调度与分配" },
    { color: COLORS.accent, text: "商户端：服务执行与排班" },
    { color: COLORS.gray, text: "结算端：佣金与资金结算" }
  ];

  legendItems.forEach((item, index) => {
    const itemY = legendY + 0.5 + index * 0.55;

    // 色块
    slide.addShape(pres.shapes.ROUNDED_RECTANGLE, {
      x: legendX + 0.15, y: itemY, w: 0.25, h: 0.2,
      fill: { color: item.color },
      line: { width: 0 },
      rectRadius: 0.05
    });

    // 说明文字
    slide.addText(item.text, {
      x: legendX + 0.5, y: itemY - 0.05, w: 1.4, h: 0.3,
      fontSize: 8,
      fontFace: FONT_CH,
      color: COLORS.dark,
      align: "left",
      valign: "middle",
      margin: 0
    });
  });

  // ========== 底部数据流示意 ==========
  const bottomY = 4.6;

  // 底部背景条
  slide.addShape(pres.shapes.ROUNDED_RECTANGLE, {
    x: 0.4, y: bottomY, w: 7.0, h: 0.55,
    fill: { color: COLORS.white, transparency: 50 },
    line: { color: COLORS.light, width: 1 },
    rectRadius: 0.08
  });

  // 数据流标签
  slide.addText("数据流转：", {
    x: 0.5, y: bottomY + 0.05, w: 0.9, h: 0.45,
    fontSize: 9,
    fontFace: FONT_CH,
    color: COLORS.secondary,
    bold: true,
    align: "left",
    valign: "middle",
    margin: 0
  });

  // 流转路径说明
  const flowPath = "用户下单 → 支付成功 → 订单派发 → 商户接单 → 技师打卡 → 服务核销 → 佣金结算";
  slide.addText(flowPath, {
    x: 1.4, y: bottomY + 0.05, w: 5.8, h: 0.45,
    fontSize: 9,
    fontFace: FONT_CH,
    color: COLORS.dark,
    align: "left",
    valign: "middle",
    margin: 0
  });

  // ========== 页码徽章 ==========
  addPageBadge(slide, pres, 9.3, 5.1, "5");

  return slide;
}

// 样式配置 - Soft & Balanced
const FONT_CH = "Microsoft YaHei";
const FONT_EN = "Arial";
const LAYOUT = { width: 10, height: 5.625 };

// 配色方案 - Pure Tech Blue (默认)
const COLORS = {
  primary: "03045e",
  secondary: "0077b6",
  accent: "00b4d8",
  light: "90e0ef",
  bg: "caf0f8",
  white: "FFFFFF",
  dark: "023047",
  gray: "6699a0"
};

// 导出生成函数
module.exports = { createSlide, COLORS, LAYOUT };
