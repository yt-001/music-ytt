/** @type {import('tailwindcss').Config} */
export default {
  content: [
    "./index.html",
    "./src/**/*.{vue,js,ts,jsx,tsx}",
  ],
  darkMode: "class",
  theme: {
    extend: {
      colors: {
        // 主色调
        "primary": "#006a3b",
        "primary-dim": "#005c32",
        "primary-container": "#85f0aa",
        "primary-fixed": "#85f0aa",
        "primary-fixed-dim": "#77e19d",
        "on-primary": "#ccffd7",
        "on-primary-container": "#005930",
        "on-primary-fixed": "#004423",
        "on-primary-fixed-variant": "#006437",

        // 次要色调
        "secondary": "#874e00",
        "secondary-dim": "#764400",
        "secondary-container": "#ffc791",
        "secondary-fixed": "#ffc791",
        "secondary-fixed-dim": "#ffb467",
        "on-secondary": "#fff0e5",
        "on-secondary-container": "#6a3c00",
        "on-secondary-fixed": "#4f2c00",
        "on-secondary-fixed-variant": "#774400",

        // 第三色调
        "tertiary": "#b70049",
        "tertiary-dim": "#a1003f",
        "tertiary-container": "#ff8fa4",
        "tertiary-fixed": "#ff8fa4",
        "tertiary-fixed-dim": "#ff7794",
        "on-tertiary": "#ffeff0",
        "on-tertiary-container": "#670025",
        "on-tertiary-fixed": "#390011",
        "on-tertiary-fixed-variant": "#77002d",

        // 错误色调
        "error": "#b02500",
        "error-dim": "#b92902",
        "error-container": "#f95630",
        "on-error": "#ffefec",
        "on-error-container": "#520c00",

        // 表面层级
        "surface": "#f7f7ef",
        "surface-dim": "#d3d5cb",
        "surface-bright": "#f7f7ef",
        "surface-tint": "#006a3b",
        "surface-variant": "#dcded4",
        "surface-container": "#e8e9e0",
        "surface-container-low": "#f1f1e9",
        "surface-container-lowest": "#ffffff",
        "surface-container-high": "#e2e3da",
        "surface-container-highest": "#dcded4",

        // 其他
        "background": "#f7f7ef",
        "on-background": "#2d2f2a",
        "on-surface": "#2d2f2a",
        "on-surface-variant": "#5b5c56",
        "outline": "#767771",
        "outline-variant": "#adaea6",
        "inverse-surface": "#0d0f0b",
        "inverse-on-surface": "#9c9d97",
        "inverse-primary": "#85f0aa",
      },
      fontFamily: {
        "headline": ["Plus Jakarta Sans", "Noto Sans SC", "sans-serif"],
        "body": ["Be Vietnam Pro", "Noto Sans SC", "sans-serif"],
        "label": ["Be Vietnam Pro", "Noto Sans SC", "sans-serif"],
      },
      borderRadius: {
        "DEFAULT": "0.25rem",
        "lg": "0.5rem",
        "xl": "0.75rem",
        "2xl": "1rem",
        "3xl": "1.5rem",
        "full": "9999px",
      },
    },
  },
  plugins: [],
}
