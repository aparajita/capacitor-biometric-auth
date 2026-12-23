import path from 'node:path'

import { includeIgnoreFile } from '@eslint/compat'
import js from '@eslint/js'
import eslintComments from '@eslint-community/eslint-plugin-eslint-comments/configs'
import {
  configureVueProject,
  defineConfigWithVueTs,
  vueTsConfigs,
} from '@vue/eslint-config-typescript'
import prettier from 'eslint-config-prettier/flat'

import oxlint from 'eslint-plugin-oxlint'
import * as regexp from 'eslint-plugin-regexp'
import unicorn from 'eslint-plugin-unicorn'
import pluginVue from 'eslint-plugin-vue'
import globals from 'globals'
import { neostandard } from 'neostandard'

import baseConfig from './eslint-base-config.mjs'
import importConfig from './eslint-import-config.mjs'
import stylisticConfig from './eslint-stylistic-config.mjs'
import typescriptConfig from './eslint-typescript-config.mjs'
import unicornConfig from './eslint-unicorn-config.mjs'
import vueConfig from './eslint-vue-config.mjs'

// Otherwise the no-unsafe-* rules are turned off for every .ts and .vue file
configureVueProject({ allowComponentTypeUnsafety: false })

const defaultExport = defineConfigWithVueTs(
  includeIgnoreFile(path.resolve(import.meta.dirname, '../.gitignore')),
  {
    name: 'eslint/recommended',
    ...js.configs.recommended,
  },
  eslintComments.recommended,
  neostandard({
    files: ['**/*.{js,cjs,mjs,ts,vue}'],
    ts: false,
  }),
  unicorn.configs.recommended,
  regexp.configs.recommended,

  // Node.js Configuration
  {
    name: 'node/globals',
    files: ['**/*.{js,cjs,mjs}'],
    languageOptions: {
      globals: {
        ...globals.node,
      },
    },
  },

  // TypeScript Configuration (for all .ts/.vue files)
  vueTsConfigs.recommendedTypeChecked,
  vueTsConfigs.stylisticTypeChecked,
  ...pluginVue.configs['flat/recommended'],

  // Shared custom configs
  baseConfig,
  {
    name: 'comments/override',
    rules: {
      '@eslint-community/eslint-comments/no-unlimited-disable': 'off', // oxlint unicorn/no-abusive-eslint-disable handles this
    },
  },
  importConfig,
  stylisticConfig,
  typescriptConfig,
  unicornConfig,

  // Vue-specific overrides
  vueConfig,

  // Must follow every config that turns on rules, so that none runs twice
  oxlint.buildFromOxlintConfigFile(
    path.resolve(import.meta.dirname, '../oxlint.config.jsonc'),
  ),

  // Prettier must be last
  prettier,
)

export default defaultExport
