# Tasks: AI 创达学堂本地化智能培训平台

**Input**: Design documents from `d:\ideaProjects\workSpace02\specs\001-ai-learning-platform\`  
**Prerequisites**: `plan.md`、`spec.md`、`research.md`、`data-model.md`、`contracts/api.yaml`、`quickstart.md`

**Tests**: 按需求不单独产出测试案例与测试任务。  
**Organization**: 任务按用户故事分组，确保可独立交付。
**Execution Status**: 已完成实现与联调，`T001` 到 `T063` 全部已落地（包含前后端启动验证）。

## Format: `[ID] [P?] [Story] Description`

- **[P]**: 可并行（不同文件、无直接依赖）
- **[Story]**: 对应用户故事（US1/US2/US3）
- 每个任务都包含明确文件路径

## Phase 1: Setup (Shared Infrastructure)

**Purpose**: 初始化前后端工程与目录骨架

- [x] T001 创建后端 Maven 工程骨架于 `d:\ideaProjects\workSpace02\backend\pom.xml`
- [x] T002 [P] 创建后端基础目录于 `d:\ideaProjects\workSpace02\backend\src\main\java\com\chuangda\`
- [x] T003 [P] 创建后端配置目录与初始配置于 `d:\ideaProjects\workSpace02\backend\src\main\resources\application.yml`
- [x] T004 创建前端 Vue3 工程骨架于 `d:\webStormProjects\workSpace04\frontend\package.json`
- [x] T005 [P] 创建前端路由与页面目录于 `d:\webStormProjects\workSpace04\frontend\src\pages\`
- [x] T006 [P] 创建前端公共布局目录于 `d:\webStormProjects\workSpace04\frontend\src\layout\`
- [x] T007 创建项目总览文档并固定目录约束于 `d:\ideaProjects\workSpace02\README.md`

---

## Phase 2: Foundational (Blocking Prerequisites)

**Purpose**: 所有用户故事的共享基础能力（完成前不进入 US 开发）

- [x] T008 初始化数据库脚本与基础表结构于 `d:\ideaProjects\workSpace02\backend\src\main\resources\db\schema.sql`
- [x] T009 [P] 配置 MyBatis-Plus 与通用持久层于 `d:\ideaProjects\workSpace02\backend\src\main\java\com\chuangda\common\config\MybatisPlusConfig.java`
- [x] T010 [P] 配置 Spring Security + RBAC 骨架于 `d:\ideaProjects\workSpace02\backend\src\main\java\com\chuangda\auth\config\SecurityConfig.java`
- [x] T011 [P] 配置统一异常处理与返回体于 `d:\ideaProjects\workSpace02\backend\src\main\java\com\chuangda\common\web\GlobalExceptionHandler.java`
- [x] T012 [P] 配置结构化日志与日志切面于 `d:\ideaProjects\workSpace02\backend\src\main\java\com\chuangda\common\log\OperationLogAspect.java`
- [x] T013 配置本地缓存与缓存策略于 `d:\ideaProjects\workSpace02\backend\src\main\java\com\chuangda\common\cache\CacheConfig.java`
- [x] T014 配置本地文件存储根目录于 `d:\ideaProjects\workSpace02\backend\storage\`
- [x] T015 配置 AI 客户端基础类并写入固定 llm 参数于 `d:\ideaProjects\workSpace02\backend\src\main\java\com\chuangda\ai\config\AiClientConfig.java`
- [x] T016 [P] 创建前端 API 请求封装与鉴权拦截于 `d:\webStormProjects\workSpace04\frontend\src\api\http.ts`
- [x] T017 [P] 创建前端全局状态（用户/权限/菜单）于 `d:\webStormProjects\workSpace04\frontend\src\stores\app.ts`
- [x] T018 固化页面风格变量（颜色、间距、卡片、表格）于 `d:\webStormProjects\workSpace04\frontend\src\styles\theme.scss`

**Checkpoint**: 基础能力完成，可进入各用户故事并行开发

---

## Phase 3: User Story 1 - 员工使用 AI 助教完成学习任务 (Priority: P1) 🎯 MVP

**Goal**: 员工端实现“问-找-学-续播”完整链路  
**Independent Test**: 员工登录后可提问、可语义搜索课程、可进入课程并恢复学习进度

### Implementation for User Story 1

- [x] T019 [P] [US1] 创建 AI 会话实体与映射于 `d:\ideaProjects\workSpace02\backend\src\main\java\com\chuangda\ai\domain\AiSession.java`
- [x] T020 [P] [US1] 创建知识文档与切片实体于 `d:\ideaProjects\workSpace02\backend\src\main\java\com\chuangda\knowledge\domain\KnowledgeDoc.java`
- [x] T021 [P] [US1] 创建课程与章节实体于 `d:\ideaProjects\workSpace02\backend\src\main\java\com\chuangda\learning\domain\Course.java`
- [x] T022 [US1] 实现语义搜索策略接口与默认策略于 `d:\ideaProjects\workSpace02\backend\src\main\java\com\chuangda\ai\service\strategy\CourseSearchStrategy.java`
- [x] T023 [US1] 实现 AI 助教服务（含来源引用）于 `d:\ideaProjects\workSpace02\backend\src\main\java\com\chuangda\ai\service\AiAssistantService.java`
- [x] T024 [US1] 实现学习进度服务（乐观锁 + 幂等）于 `d:\ideaProjects\workSpace02\backend\src\main\java\com\chuangda\learning\service\LearningProgressService.java`
- [x] T025 [US1] 实现 AI 问答接口 `/ai/assistant/ask` 于 `d:\ideaProjects\workSpace02\backend\src\main\java\com\chuangda\ai\controller\AiAssistantController.java`
- [x] T026 [US1] 实现语义搜课接口 `/ai/search/courses` 于 `d:\ideaProjects\workSpace02\backend\src\main\java\com\chuangda\ai\controller\AiSearchController.java`
- [x] T027 [US1] 实现学习任务与进度接口于 `d:\ideaProjects\workSpace02\backend\src\main\java\com\chuangda\learning\controller\LearningController.java`
- [x] T028 [P] [US1] 实现前台顶栏与首页布局对齐于 `d:\webStormProjects\workSpace04\frontend\src\pages\portal\HomePage.vue`
- [x] T029 [P] [US1] 实现“我的学习”页面对齐于 `d:\webStormProjects\workSpace04\frontend\src\pages\portal\MyLearningPage.vue`
- [x] T030 [P] [US1] 实现“在线课堂”页面与任务筛选于 `d:\webStormProjects\workSpace04\frontend\src\pages\portal\OnlineClassPage.vue`
- [x] T031 [US1] 实现 AI 助教浮窗组件于 `d:\webStormProjects\workSpace04\frontend\src\components\ai\AiAssistantWidget.vue`
- [x] T032 [US1] 实现课程语义搜索组件于 `d:\webStormProjects\workSpace04\frontend\src\components\learning\SemanticCourseSearch.vue`
- [x] T033 [US1] 接通前端 AI 与学习 API 于 `d:\webStormProjects\workSpace04\frontend\src\api\ai.ts`

**Checkpoint**: US1 可独立演示并具备 MVP 价值

---

## Phase 4: User Story 2 - 运营管理员配置培训并追踪效果 (Priority: P2)

**Goal**: 后台完成组织管理、模板管理、任务规则与报表看板闭环  
**Independent Test**: 管理员可配置组织与模板、下发任务并查看统计报表

### Implementation for User Story 2

- [x] T034 [P] [US2] 创建组织/员工实体与映射于 `d:\ideaProjects\workSpace02\backend\src\main\java\com\chuangda\org\domain\Organization.java`
- [x] T035 [P] [US2] 创建模板配置实体与映射于 `d:\ideaProjects\workSpace02\backend\src\main\java\com\chuangda\template\domain\PortalModuleConfig.java`
- [x] T036 [P] [US2] 创建学习报表快照实体于 `d:\ideaProjects\workSpace02\backend\src\main\java\com\chuangda\report\domain\LearningReportSnapshot.java`
- [x] T037 [US2] 实现组织与员工管理服务于 `d:\ideaProjects\workSpace02\backend\src\main\java\com\chuangda\org\service\OrgManageService.java`
- [x] T038 [US2] 实现模板管理服务于 `d:\ideaProjects\workSpace02\backend\src\main\java\com\chuangda\template\service\TemplateManageService.java`
- [x] T039 [US2] 实现后台运营报表服务于 `d:\ideaProjects\workSpace02\backend\src\main\java\com\chuangda\report\service\AdminReportService.java`
- [x] T040 [US2] 实现后台汇总接口 `/admin/dashboard/summary` 于 `d:\ideaProjects\workSpace02\backend\src\main\java\com\chuangda\report\controller\AdminDashboardController.java`
- [x] T041 [US2] 实现组织管理接口组于 `d:\ideaProjects\workSpace02\backend\src\main\java\com\chuangda\org\controller\OrgController.java`
- [x] T042 [US2] 实现模板管理接口组于 `d:\ideaProjects\workSpace02\backend\src\main\java\com\chuangda\template\controller\TemplateController.java`
- [x] T043 [P] [US2] 实现后台主布局与左侧菜单对齐于 `d:\webStormProjects\workSpace04\frontend\src\pages\admin\AdminLayout.vue`
- [x] T044 [P] [US2] 实现“我的企业/员工管理”页面于 `d:\webStormProjects\workSpace04\frontend\src\pages\admin\OrgEmployeePage.vue`
- [x] T045 [P] [US2] 实现“模板管理”页面于 `d:\webStormProjects\workSpace04\frontend\src\pages\admin\TemplateManagePage.vue`
- [x] T046 [P] [US2] 实现“学习规则/任务规则”页面于 `d:\webStormProjects\workSpace04\frontend\src\pages\admin\LearningRulePage.vue`
- [x] T047 [US2] 实现“报表中心”筛选与统计看板于 `d:\webStormProjects\workSpace04\frontend\src\pages\admin\ReportCenterPage.vue`
- [x] T048 [US2] 接通后台管理 API 于 `d:\webStormProjects\workSpace04\frontend\src\api\admin.ts`

**Checkpoint**: US2 可独立演示并可对培训过程进行运营管理

---

## Phase 5: User Story 3 - 平台在高峰期保持稳定与可观测 (Priority: P3)

**Goal**: 完成高并发处理、锁冲突治理、异步解耦与可观测能力  
**Independent Test**: 并发写入进度/积分时系统可保持一致性且日志可追踪

### Implementation for User Story 3

- [x] T049 [P] [US3] 实现积分账户与流水实体于 `d:\ideaProjects\workSpace02\backend\src\main\java\com\chuangda\points\domain\PointsAccount.java`
- [x] T050 [P] [US3] 实现本地异步事件模型于 `d:\ideaProjects\workSpace02\backend\src\main\java\com\chuangda\common\event\DomainEvent.java`
- [x] T051 [US3] 实现学习进度并发更新防冲突策略于 `d:\ideaProjects\workSpace02\backend\src\main\java\com\chuangda\learning\service\concurrency\LearningProgressConcurrencyService.java`
- [x] T052 [US3] 实现积分幂等记账服务于 `d:\ideaProjects\workSpace02\backend\src\main\java\com\chuangda\points\service\PointsLedgerService.java`
- [x] T053 [US3] 实现本地事件总线与观察者机制于 `d:\ideaProjects\workSpace02\backend\src\main\java\com\chuangda\common\event\DomainEventPublisher.java`
- [x] T054 [US3] 实现线程池隔离与异步任务配置于 `d:\ideaProjects\workSpace02\backend\src\main\java\com\chuangda\common\async\AsyncExecutorConfig.java`
- [x] T055 [US3] 实现限流与热点缓存策略于 `d:\ideaProjects\workSpace02\backend\src\main\java\com\chuangda\common\rate\LocalRateLimiter.java`
- [x] T056 [US3] 增加并发关键链路操作日志于 `d:\ideaProjects\workSpace02\backend\src\main\java\com\chuangda\common\log\BizTraceLogService.java`
- [x] T057 [P] [US3] 实现后台并发监控面板组件于 `d:\webStormProjects\workSpace04\frontend\src\pages\admin\components\ConcurrencyMetricsPanel.vue`
- [x] T058 [US3] 增加并发异常可视化提示于 `d:\webStormProjects\workSpace04\frontend\src\components\common\ConcurrentConflictNotice.vue`

**Checkpoint**: US3 可独立演示平台稳定性与可观测能力

---

## Phase 6: Polish & Cross-Cutting Concerns

**Purpose**: 跨故事优化、文档与启动完善

- [x] T059 [P] 汇总并更新启动说明（含固定 llm 配置）于 `d:\ideaProjects\workSpace02\specs\001-ai-learning-platform\quickstart.md`
- [x] T060 [P] 更新项目实现说明与设计模式映射于 `d:\ideaProjects\workSpace02\README.md`
- [x] T061 优化前后台页面视觉一致性（间距/字号/卡片/筛选栏）于 `d:\webStormProjects\workSpace04\frontend\src\styles\theme.scss`
- [x] T062 梳理 API 契约与控制器映射一致性于 `d:\ideaProjects\workSpace02\specs\001-ai-learning-platform\contracts\api.yaml`
- [x] T063 执行 quickstart 启动自检并记录结果于 `d:\ideaProjects\workSpace02\specs\001-ai-learning-platform\quickstart.md`

---

## Dependencies & Execution Order

### Phase Dependencies

- Phase 1（Setup）: 无依赖
- Phase 2（Foundational）: 依赖 Phase 1 完成，阻塞所有用户故事
- Phase 3/4/5（US1/US2/US3）: 均依赖 Phase 2 完成，可并行或按优先级串行
- Phase 6（Polish）: 依赖目标用户故事完成

### User Story Dependencies

- **US1 (P1)**: 仅依赖 Foundational，可先做 MVP
- **US2 (P2)**: 依赖 Foundational，与 US1 无硬依赖，可并行
- **US3 (P3)**: 依赖 Foundational，可在 US1/US2 后增强或并行推进

### Within Each User Story

- 先实体/配置，再服务，再接口，再前端页面，再联调收口
- 标记为 [P] 的任务可并行执行

### Parallel Opportunities

- Setup 阶段：T002/T003、T005/T006 可并行
- Foundational 阶段：T009/T010/T011/T012/T016/T017 可并行
- US1 阶段：T019/T020/T021、T028/T029/T030 可并行
- US2 阶段：T034/T035/T036、T043/T044/T045/T046 可并行
- US3 阶段：T049/T050、T057 与后端并发治理任务可并行

---

## Parallel Example: User Story 1

```bash
# 可并行任务示例（US1）
T019: Create AiSession entity in backend/.../ai/domain/AiSession.java
T020: Create KnowledgeDoc entity in backend/.../knowledge/domain/KnowledgeDoc.java
T021: Create Course entity in backend/.../learning/domain/Course.java

T028: Implement portal home page in frontend/src/pages/portal/HomePage.vue
T029: Implement my-learning page in frontend/src/pages/portal/MyLearningPage.vue
T030: Implement online-class page in frontend/src/pages/portal/OnlineClassPage.vue
```

---

## Implementation Strategy

### MVP First (US1 Only)

1. 完成 Phase 1 与 Phase 2
2. 完成 Phase 3（US1）
3. 进行功能演示（AI 助教 + 搜课 + 学习进度）

### Incremental Delivery

1. 交付 US1（员工端核心价值）
2. 叠加 US2（运营后台闭环）
3. 叠加 US3（并发与可观测增强）
4. 最后执行 Phase 6 统一收口

### Parallel Team Strategy

- 开发 A：后端领域与接口
- 开发 B：前端页面与交互
- 开发 C：并发治理与日志观测

---

## Notes

- 任务已按“无测试案例文档”要求生成
- 所有关键路径均给出明确文件落点
- 可随时从 US1 作为 MVP 起步
