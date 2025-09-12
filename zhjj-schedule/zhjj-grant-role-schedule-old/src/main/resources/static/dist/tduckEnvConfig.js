//tduckEnvConfig 配置登录模式
const tduckEnvConfig = {
  // 本地运行development:[ isLoginAutoByToken：false ,isShowUserPrivate:true]
  // 打包运行production:[ isLoginAutoByToken：true ,isShowUserPrivate:false]
  // 登录页面自动登录开关 ,true为token自动登录，false为页面账号密码登录
  isLoginAutoByToken: false,
  // 是否拉取网站配置信息
  isGetSystemInfoConfig: false,

  // 问卷是否显示用户个人头像
  isShowUserAvatar: false,
  // 问卷是否显示个人中心面板,  true为展示，false为屏蔽
  isShowUserPrivate: false,
  // 显示个人 退出按钮  true为展示，false为屏蔽
  isShowUserLogout: true,
  //  默认菜单展开，'/project'问卷星,'/'综合处
  defaultExpandedMenu: ['/', '/project', '/xsxc'],

  // tduck运行的路由配置,
  // 问卷星模块为 null,undefined,'','pro'
  // 综合处模块为 'customs'
  routerCofig: 'treasure',
  //  是否显示水印
  isShowWatermark: true,
  // 下载文件时的前缀
  downloadFilePrefix: 'http://',
  //  是否使用部门用户树前端缓存
  isUsingTduckDeptUserTreeCookie: false,
  //  智慧纪检门户地址
  zhjjMenhuUrl: 'http://8.142.85.222/#/home',
  //  首页显示设置  FOEM 表示显示问卷情况，WORKFLOW 表示显示工作流情况 , XSXC 表示 巡察柱状图
  dashboardStyle: 'TREASURE',
  // 部署类型， 1.nginx:打包后部署在服务器上；2.exe: 打包后安装在windows桌面上
  deployType: 'nginx',
  // 是否初始化websocket
  isInitWebSocket: false
}
