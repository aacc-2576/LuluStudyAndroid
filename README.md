# 考研年度计划 Android

将原始《考研计划大纲.html》封装为 Android WebView APK。

- 保留原始计划、阶段、科目、目标分数和编辑交互。
- 使用 WebView DOM Storage 将任务勾选、计划修改和目标分数保存在本机。
- 原 HTML 可通过页面内下载按钮导出。
- GitHub Actions 自动构建 Debug APK，产物名为 `Kaoyan-Plan-debug-apk`。


Build workflow: `.github/workflows/build-apk.yml` (push / manual dispatch).
