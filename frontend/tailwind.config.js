/** @type {import('tailwindcss').Config} */
export default {
  content: [
    "./index.html",
    "./src/**/*.{js,ts,jsx,tsx}",
  ],
  theme: {
    extend: {
      colors: {
        dark: {
          900: '#030712',
          800: '#090F24',
          700: '#111A3E',
          600: '#1D2A62'
        },
        forge: {
          cyan: '#06B6D4',
          orange: '#F97316',
          violet: '#8B5CF6',
          success: '#10B981'
        }
      }
    },
  },
  plugins: [],
}
