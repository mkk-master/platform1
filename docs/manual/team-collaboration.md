# Team Collaboration Rules (Zh-CN)

## 1. 分支管理

- `main`：稳定可发布分支，禁止直接提交。
- `dev`：团队日常集成分支。
- 功能分支从 `dev` 拉取，命名建议：
  - `feat/模块-功能`
  - `fix/模块-问题`
  - `docs/文档主题`
  - `refactor/模块-重构点`

## 2. 提交规范

采用 Conventional Commits：

`type(scope): subject`

常用 `type`：

- `feat` 新功能
- `fix` 修复
- `docs` 文档
- `refactor` 重构
- `test` 测试
- `chore` 工程维护

示例：

- `feat(auth): 实现用户登录接口`
- `fix(frontend): 修复未登录跳转逻辑`

## 3. PR 规范

每个 PR 只做一件事，目标分支默认 `dev`。

提 PR 前检查：

1. 同步最新 `dev`。
2. 本地可运行（前后端至少启动成功）。
3. 描述清楚改动原因、影响范围、测试步骤。

合并要求：

- 至少 1 人 Review 通过。
- 使用 Squash Merge，保持历史整洁。

## 4. Code Review 关注点

- 业务逻辑是否正确。
- 是否有安全隐患（鉴权、输入校验、敏感信息）。
- 是否影响上下游接口。
- 异常和边界场景是否处理。
- 可读性是否达标（命名、结构、注释）。

## 5. 冲突处理

- 先拉取最新 `dev`，再在本地解决冲突。
- 解决后重新自测，再请求复审。
- 冲突较大时拆小 PR，降低评审难度。

## 6. 禁止事项

- 禁止提交 `node_modules`、`target`、本地 IDE 配置。
- 禁止提交 `.env`、密钥、数据库账号密码。
- 禁止未评审直接合并到 `main`。
