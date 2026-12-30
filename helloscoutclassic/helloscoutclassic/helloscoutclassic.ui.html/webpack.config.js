const baseConfig = require('@eclipse-scout/cli/scripts/webpack-defaults');

module.exports = (env, args) => {
  args.resDirArray = ['src/main/resources/WebContent', 'node_modules/@eclipse-scout/core/res'];
  const config = baseConfig(env, args);

  config.entry = {
    'helloscoutclassic': './src/main/js/helloscoutclassic.ts',
    'login': './src/main/js/login.ts',
    'logout': './src/main/js/logout.ts',
    'helloscoutclassic-theme': './src/main/js/helloscoutclassic-theme.less',
    'helloscoutclassic-theme-dark': './src/main/js/helloscoutclassic-theme-dark.less'
  };

  return config;
};
