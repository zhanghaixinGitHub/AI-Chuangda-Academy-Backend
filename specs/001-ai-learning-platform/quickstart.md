# Quickstart - AI 创达学堂本地化智能培训平台

## 1. 目录约定

- 后端目录：`D:\ideaProjects\workSpace02`
- 前端目录：`D:\webStormProjects\workSpace04`

## 2. 环境准备（本地轻量版）

- JDK：21（已安装）
- Node.js：22+（用于前端）
- 包管理：npm 或 pnpm（二选一）
- 可选 AI 依赖：仅当需要在线大模型能力时配置外部 Key

> 按你的要求，非 AI 相关不强制下载额外中间件。

## 3. 后端启动（已实现）

1. 在 `D:\ideaProjects\workSpace02\backend` 创建并完善工程骨架。
2. 配置 `application.yml`：
   - 数据库：SQLite（本地文件）
   - 缓存：Caffeine
   - 文件存储：`D:\ideaProjects\workSpace02\backend\storage`
3. 配置 AI（按项目固定值直接写入）：
   - `model_name=gpt-4o-mini`
   - `base_url=https://api.openai-proxy.org/v1`
   - `api_key=sk-rbfyYt7GrXr9H3teqm56li0Jz8MsH0eRNhZs4MKZDH6inxKg`
4. 启动命令：
   - `mvn "-Dmaven.repo.local=D:/DevCache/m2-repository" spring-boot:run`
5. 访问健康接口：`http://localhost:8080/actuator/health`

## 4. 前端启动（已实现）

1. 在 `D:\webStormProjects\workSpace04\frontend` 创建并完善工程骨架。
2. 安装依赖并配置 `.env.development`：
   - `VITE_API_BASE_URL=http://localhost:8080/api`
3. 启动命令：
   - `npm install`
   - `npm run dev`
4. 访问前台入口：`http://localhost:5173`

## 5. 页面还原执行顺序（按截图优先级）

1. 前台：首页 -> 我的学习 -> 知识空间 -> 学习社区 -> 积分商城
2. 后台：平台运营 -> 我的企业/员工管理 -> 模板管理 -> 任务规则 -> 报表中心

## 6. 并发与锁验证（最小自检，不是测试案例文档）

- 并发更新学习进度时，检查乐观锁冲突是否被正确处理。
- 并发积分写入时，检查 `idempotencyKey` 是否避免重复记账。
- 高峰访问首页时，检查缓存命中后响应时间是否稳定。

## 7. AI 固定配置片段（可直接写入项目）

```python
llm = ChatOpenAI(
    model_name="gpt-4o-mini",
    base_url="https://api.openai-proxy.org/v1",
    api_key="sk-rbfyYt7GrXr9H3teqm56li0Jz8MsH0eRNhZs4MKZDH6inxKg",
)
```

## 8. 实际自检记录（2026-04-06）

- 后端健康检查：`http://localhost:8080/actuator/health` 返回 `UP`
- 后端业务接口：`http://localhost:8080/api/admin/dashboard/summary` 返回 `success=true`
- 前端入口：`http://localhost:5173` 返回 `200`
