# Implementation Plan: AI 创达学堂本地化智能培训平台

**Branch**: `001-ai-learning-platform` | **Date**: 2026-04-06 | **Spec**: `d:\ideaProjects\workSpace02\specs\001-ai-learning-platform\spec.md`
**Input**: Feature specification from `d:\ideaProjects\workSpace02\specs\001-ai-learning-platform\spec.md`

## Summary

本计划面向“前后端分离 + 本地可运行 + AI 优先”的企业培训平台交付。项目将以你给的参考页面为高保真目标进行 UI 信息架构还原，重点建设 AI 助教、语义检索、学习任务闭环与后台运营能力；同时将 Docker、MinIO、XXL-JOB、ELK 等重型依赖替换为轻量本地方案，优先保证在仅有 JDK 的开发机上可启动、可演示、可持续扩展。

## Technical Context

<!--
  ACTION REQUIRED: Replace the content in this section with the technical details
  for the project. The structure here is presented in advisory capacity to guide
  the iteration process.
-->

**Language/Version**: Java 21（后端）、TypeScript + Vue 3（前端）  
**Primary Dependencies**: Spring Boot、Spring AI、Spring Security、MyBatis-Plus、Caffeine、SQLite/H2、Vue3、Vite、Pinia、Element Plus、ECharts  
**Storage**: SQLite（默认）+ 本地文件存储（替代对象存储）+ Caffeine 本地缓存  
**Testing**: 按你的要求不单独产出测试案例文档；仅保留最小可运行自检步骤  
**Target Platform**: Windows 本地开发机（优先），兼容通用桌面开发环境
**Project Type**: 前后端分离 Web 应用（员工前台 + 运营后台）  
**Performance Goals**: 首屏接口 p95 < 300ms（缓存命中场景），关键学习写入链路可承载 300+ 并发用户  
**Constraints**: 无 Docker/无中间件强依赖；AI 相关可联网，非 AI 依赖尽量本地化；按当前项目要求可直接使用固定 AI Key 配置  
**Scale/Scope**: 首期交付 12-15 个核心页面（含前后台），覆盖学习、知识、社区、积分、组织、模板、报表

## Constitution Check

*GATE: Must pass before Phase 0 research. Re-check after Phase 1 design.*

当前 `.specify/memory/constitution.md` 仍为占位模板，采用临时治理门禁：

- 门禁 G1：必须满足“本地轻量可启动”，禁止引入必须外置部署的重型基础设施。
- 门禁 G2：必须突出 AI 主链路（AI 助教、语义检索、个性化推荐至少落地其二）。
- 门禁 G3：页面信息架构必须对齐参考截图（前台导航、后台左侧菜单、列表筛选布局风格）。
- 门禁 G4：按用户要求不单独输出测试案例文档。
- 门禁 G5：必须提供详细中文启动文档与环境变量说明。

门禁状态（Phase 0 前）：全部通过（Provisional）。

## Project Structure

### Documentation (this feature)

```text
specs/001-ai-learning-platform/
├── plan.md
├── research.md
├── data-model.md
├── quickstart.md
├── contracts/
│   └── api.yaml
└── tasks.md
```

### Source Code (repository root)

```text
# 后端（固定目录）
d:\ideaProjects\workSpace02\
├── backend\
│   ├── src\main\java\com\chuangda\
│   │   ├── common\             # 通用响应、异常、日志、工具
│   │   ├── auth\               # 认证授权与 RBAC
│   │   ├── ai\                 # AI 助教、检索、推荐
│   │   ├── learning\           # 学习任务、课程进度
│   │   ├── knowledge\          # 知识空间与文档检索
│   │   ├── community\          # 社区动态
│   │   ├── points\             # 积分与兑换
│   │   ├── org\                # 组织与员工管理
│   │   ├── template\           # 模板与页面配置
│   │   └── report\             # 统计报表
│   ├── src\main\resources\
│   │   ├── mapper\
│   │   ├── db\
│   │   └── application.yml
│   └── storage\                # 本地文件存储根目录
└── specs\001-ai-learning-platform\...

# 前端（固定目录）
d:\webStormProjects\workSpace04\
├── frontend\
│   ├── src\
│   │   ├── layout\             # 顶部导航/侧边菜单/通用容器
│   │   ├── pages\
│   │   │   ├── portal\         # 前台首页、我的学习、在线课堂
│   │   │   ├── knowledge\      # 知识空间
│   │   │   ├── community\      # 学习社区
│   │   │   ├── mall\           # 积分商城
│   │   │   └── admin\          # 后台运营页
│   │   ├── components\         # 表格、筛选栏、统计卡片、徽章卡片
│   │   ├── stores\             # Pinia 状态管理
│   │   └── api\                # 接口层
│   └── public\
└── docs\
```

**Structure Decision**: 采用“前后端双仓目录 + 统一规格文档”的 Web 分层结构，严格按你给定前后端目录组织；页面分区直接映射截图信息架构，便于高保真还原。

## Complexity Tracking

无门禁违规项，暂不需要复杂度豁免。

## Post-Design Constitution Re-check

- G1 本地轻量可启动：通过（已选 SQLite/Caffeine/本地文件存储替代重型组件）
- G2 AI 主链路：通过（已确定问答、语义检索、个性化推荐）
- G3 页面一致性：通过（已将参考截图纳入前后台路由与页面结构）
- G4 不输出测试案例文档：通过（计划中仅保留最小自检步骤）
- G5 启动文档：通过（`quickstart.md` 已生成）
