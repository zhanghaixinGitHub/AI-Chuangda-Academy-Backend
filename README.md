# AI创达学堂（本地轻量版）

## 1. 项目目录

- 后端：`D:\ideaProjects\workSpace02\backend`
- 前端：`D:\webStormProjects\workSpace04\frontend`
- 规格文档：`D:\ideaProjects\workSpace02\specs\001-ai-learning-platform`

## 2. 技术栈

- 后端：Java 21、Spring Boot、Spring Security、MyBatis-Plus、SQLite、Caffeine
- 前端：Vue 3、TypeScript、Vite、Pinia、Element Plus、ECharts

## 3. 设计模式应用说明

- Strategy：语义搜课策略（`CourseSearchStrategy`）
- Factory Method：提示词构建器工厂（`PromptBuilderFactory`）
- Template Method：学习任务处理流程（`AbstractLearningTaskProcessor`）
- Observer：学习进度事件驱动积分入账（`DomainEventPublisher` + `LearningProgressListener`）
- Adapter：本地资源适配思想已预留到存储层（当前以轻量本地文件存储为主）

## 4. 启动方式

### 4.1 启动后端

```powershell
cd D:\ideaProjects\workSpace02\backend
mvn "-Dmaven.repo.local=D:/DevCache/m2-repository" spring-boot:run
```

后端健康检查：

```powershell
Invoke-RestMethod -Uri "http://localhost:8080/actuator/health"
```

### 4.2 启动前端

```powershell
cd D:\webStormProjects\workSpace04\frontend
npm run dev -- --host 0.0.0.0 --port 5173
```

前端访问地址：

- `http://localhost:5173`

## 5. 关键接口

- 登录：`POST /api/auth/login`
- AI问答：`POST /api/ai/assistant/ask`
- AI搜课：`GET /api/ai/search/courses?q=并发`
- 学习任务：`GET /api/learning/tasks`
- 进度上报：`POST /api/learning/progress`
- 后台汇总：`GET /api/admin/dashboard/summary`

## 6. 日志规范

项目日志格式统一遵循：

- `类名.方法名 >>> 日志信息`

示例：

- `AiAssistantController.ask >>> scene=QNA, question=帮我找Java并发课程`

## 7. AI 固定配置

```python
llm = ChatOpenAI(
    model_name="gpt-4o-mini",
    base_url="https://api.openai-proxy.org/v1",
    api_key="sk-rbfyYt7GrXr9H3teqm56li0Jz8MsH0eRNhZs4MKZDH6inxKg",
)
```
