// compile.js - 编译所有slides生成最终PPT
const pptxgen = require('pptxgenjs');
const pres = new pptxgen();

// 设置演示文稿属性
pres.layout = 'LAYOUT_16x9';
pres.title = '美业多商户SaaS平台 - 业务流程介绍';
pres.author = 'Beauty Platform Team';
pres.subject = '业务流程汇报';

// Pure Tech Blue 配色方案
const theme = {
  primary: "03045e",    // 深蓝 - 标题/主色
  secondary: "0077b6",  // 中蓝 - 次要元素
  accent: "00b4d8",     // 亮蓝 - 强调色
  light: "90e0ef",       // 浅蓝 - 装饰
  bg: "caf0f8"          // 极浅蓝 - 背景
};

// 按顺序加载所有slides
const slideCount = 12;
for (let i = 1; i <= slideCount; i++) {
  const num = String(i).padStart(2, '0');
  try {
    const slideModule = require(`./slide-${num}.js`);
    slideModule.createSlide(pres, theme);
    console.log(`✓ Slide ${num} loaded successfully`);
  } catch (err) {
    console.error(`✗ Error loading slide-${num}.js:`, err.message);
  }
}

// 输出最终PPT
const outputPath = './output/presentation.pptx';
pres.writeFile({ fileName: outputPath })
  .then(() => {
    console.log(`\n✓ Presentation saved to: ${outputPath}`);
    console.log(`  Total slides: ${slideCount}`);
  })
  .catch(err => {
    console.error('✗ Error saving presentation:', err);
  });
