const baseConfig = require('@eclipse-scout/cli/scripts/webpack-defaults');

module.exports = (env, args) => {
  args.resDirArray = ['src/main/resources/WebContent', 'node_modules/@eclipse-scout/core/res'];
  const config = baseConfig(env, args);

  config.entry = {
    'helloscoutjs': './src/main/js/helloscoutjs.ts',
    'helloscoutjs-theme': './src/main/js/helloscoutjs-theme.less',
    'helloscoutjs-theme-dark': './src/main/js/helloscoutjs-theme-dark.less'
  };

  return config;
};
