/** @type {import('tailwindcss').Config} */
module.exports = {
  content: ["./src/**/*.{js,jsx,ts,tsx}", "./public/index.html"],
  theme: {
    extend: {
      colors: {
        // Brand purple is #C9A0DC (lilac-400). Use 700+ for text on light backgrounds.
        lilac: {
          50: "#FAF6FC",
          100: "#F3EAF8",
          200: "#E6D3EF",
          300: "#D8BBE6",
          400: "#C9A0DC",
          500: "#B282C9",
          600: "#9563AE",
          700: "#764A8C",
          800: "#56366A",
          900: "#3A2448",
        },
        ink: {
          DEFAULT: "#22152B",
          soft: "#4B3D55",
          muted: "#6F6478",
        },
        paper: "#FCFAFD",
      },
      fontFamily: {
        sans: ["Roboto", "system-ui", "sans-serif"],
      },
      maxWidth: {
        page: "76rem",
      },
    },
  },
  plugins: [],
};
