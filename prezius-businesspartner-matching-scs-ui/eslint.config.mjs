// @ts-check

import { defineConfig, globalIgnores } from 'eslint/config';
import js from '@eslint/js';
import tseslint from 'typescript-eslint';
import angular from 'angular-eslint';
import eslintConfigPrettier from 'eslint-config-prettier/flat';

export default defineConfig([
  globalIgnores(['projects/**/*', '**/node_modules', '**/dist', '**/coverage', '**/.angular', '**/target', 'src/app/modules/openapi']),
  {
    files: ['**/*.ts'],
    extends: [js.configs.recommended, tseslint.configs.recommended, angular.configs.tsRecommended, eslintConfigPrettier],
    rules: {
      "@typescript-eslint/no-require-imports": "off",
      '@typescript-eslint/no-explicit-any': 'off',
      '@typescript-eslint/no-unused-vars': 'off',
      'no-unused-vars': 'off'
    }
  },
  {
    files: ['**/*.html'],
    extends: [angular.configs.templateRecommended],
    rules: {}
  }
]);
