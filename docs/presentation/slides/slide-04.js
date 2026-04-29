/**
 * 角色体系 - Slide 04
 * 描述：平台四类角色及其使用系统说明
 */

const { SvgES } = require("pptxgenjs");
const { LAYOUT_16x9 } = require("pptxgenjs");

module.exports = {
  /**
   * 配色方案 - Pure Tech Blue
   */
  colors: {
    primary: "03045e",    // 深蓝
    secondary: "0077b6",  // 中蓝
    accent: "00b4d8",     // 亮蓝
    light: "90e0ef",      // 浅蓝
    bg: "caf0f8",         // 极浅蓝
    white: "FFFFFF",
    darkText: "1a1a2e",
    grayText: "4a4a6a"
  },

  /**
   * 字体配置
   */
  fonts: {
    chinese: "Microsoft YaHei",
    english: "Arial"
  },

  /**
   * 幻灯片尺寸
   */
  layout: LAYOUT_16x9,
  width: 10,
  height: 5.625,

  /**
   * 构建幻灯片
   * @param {object} pptx - PptxGenJS 实例
   * @returns {object} 幻灯片对象
   */
  createSlide: function(pptx) {
    const slide = pptx.addSlide();

    // 背景色
    slide.background = { color: this.colors.bg };

    // ===== 标题区域 =====
    // 标题左侧装饰线
    slide.addShape(SHAPE_RECTANGLE, {
      x: 0.5,
      y: 0.4,
      w: 0.08,
      h: 0.5,
      fill: { color: this.colors.accent }
    });

    // 标题文字
    slide.addText("角色体系", {
      x: 0.7,
      y: 0.35,
      w: 4,
      h: 0.6,
      fontSize: 32,
      fontFace: this.fonts.chinese,
      color: this.colors.primary,
      bold: true,
      margin: 0
    });

    // 标题下方分隔线
    slide.addShape(SHAPE_RECTANGLE, {
      x: 0.5,
      y: 1.05,
      w: 9,
      h: 0.015,
      fill: { color: this.colors.light }
    });

    // ===== 四列角色卡片 =====
    const roles = [
      {
        title: "C端用户",
        desc: "普通消费者，通过小程序预约服务",
        system: "微信小程序",
        iconColor: this.colors.accent
      },
      {
        title: "平台运营方",
        desc: "管理商户、技师、服务、订单、分销、结算",
        system: "后台管理系统",
        iconColor: this.colors.secondary
      },
      {
        title: "商户",
        desc: "管理归属技师，接收平台分配的订单",
        system: "后台管理系统（商户视角）",
        iconColor: this.colors.primary
      },
      {
        title: "技师",
        desc: "提供服务，扫码核销订单",
        system: "微信服务通知",
        iconColor: this.colors.accent
      }
    ];

    const cardWidth = 2.1;
    const cardHeight = 2.8;
    const startX = 0.5;
    const startY = 1.4;
    const gap = 0.27;

    roles.forEach((role, index) => {
      const cardX = startX + index * (cardWidth + gap);

      // 卡片背景（圆角矩形效果用矩形代替）
      slide.addShape(SHAPE_ROUNDED_RECTANGLE, {
        x: cardX,
        y: startY,
        w: cardWidth,
        h: cardHeight,
        fill: { color: this.colors.white },
        rectRadius: 0.1,
        shadow: {
          type: "outer",
          color: "000000",
          blur: 8,
          offset: 2,
          angle: 135,
          opacity: 0.08
        }
      });

      // 顶部色块
      slide.addShape(SHAPE_RECTANGLE, {
        x: cardX,
        y: startY,
        w: cardWidth,
        h: 0.6,
        fill: { color: role.iconColor }
      });

      // 角色名称
      slide.addText(role.title, {
        x: cardX,
        y: startY + 0.1,
        w: cardWidth,
        h: 0.4,
        fontSize: 18,
        fontFace: this.fonts.chinese,
        color: this.colors.white,
        bold: true,
        align: "center",
        valign: "middle",
        margin: 0
      });

      // 角色图标区域（圆形背景）
      const iconY = startY + 0.8;
      slide.addShape(SHAPE_OVAL, {
        x: cardX + (cardWidth - 0.7) / 2,
        y: iconY,
        w: 0.7,
        h: 0.7,
        fill: { color: this.colors.bg }
      });

      // 角色标识文字
      const iconText = role.title.charAt(0);
      slide.addText(iconText, {
        x: cardX + (cardWidth - 0.7) / 2,
        y: iconY,
        w: 0.7,
        h: 0.7,
        fontSize: 22,
        fontFace: this.fonts.chinese,
        color: role.iconColor,
        bold: true,
        align: "center",
        valign: "middle",
        margin: 0
      });

      // 角色说明
      slide.addText(role.desc, {
        x: cardX + 0.15,
        y: iconY + 0.85,
        w: cardWidth - 0.3,
        h: 0.7,
        fontSize: 11,
        fontFace: this.fonts.chinese,
        color: this.colors.darkText,
        align: "center",
        valign: "top",
        margin: 0
      });

      // 使用系统标签背景
      const tagY = startY + cardHeight - 0.6;
      slide.addShape(SHAPE_ROUNDED_RECTANGLE, {
        x: cardX + 0.2,
        y: tagY,
        w: cardWidth - 0.4,
        h: 0.4,
        fill: { color: this.colors.light },
        rectRadius: 0.05
      });

      // 使用系统标签文字
      slide.addText(role.system, {
        x: cardX + 0.2,
        y: tagY,
        w: cardWidth - 0.4,
        h: 0.4,
        fontSize: 10,
        fontFace: this.fonts.chinese,
        color: this.colors.primary,
        align: "center",
        valign: "middle",
        margin: 0
      });
    });

    // ===== 右下角页码徽章 =====
    const badgeX = 9.3;
    const badgeY = 5.1;
    const badgeSize = 0.35;

    // 圆形徽章背景
    slide.addShape(SHAPE_OVAL, {
      x: badgeX,
      y: badgeY,
      w: badgeSize,
      h: badgeSize,
      fill: { color: this.colors.secondary }
    });

    // 页码数字
    slide.addText("4", {
      x: badgeX,
      y: badgeY,
      w: badgeSize,
      h: badgeSize,
      fontSize: 14,
      fontFace: this.fonts.english,
      color: this.colors.white,
      bold: true,
      align: "center",
      valign: "middle",
      margin: 0
    });

    return slide;
  }
};

// 引用 pptxgenjs 的 shape 类型
const SHAPE_RECTANGLE = "rect";
const SHAPE_OVAL = "ellipse";
const SHAPE_ROUNDED_RECTANGLE = "roundRect";
