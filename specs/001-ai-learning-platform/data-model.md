# Data Model - AI 创达学堂本地化智能培训平台

## 1. 用户与组织域

### User（用户）
- id
- username
- realName
- email
- mobile
- status（ENABLED/DISABLED）
- orgId
- roles（多对多）
- createdAt / updatedAt

### Role（角色）
- id
- roleCode
- roleName
- dataScope（ALL/ORG/SELF）

### Organization（组织）
- id
- parentId
- orgName
- orgType
- path

## 2. 学习与课程域

### Course（课程）
- id
- courseCode
- courseName
- category
- level
- publishStatus（DRAFT/PUBLISHED/OFFLINE）
- coverUrl
- hours

### CourseChapter（课程章节）
- id
- courseId
- chapterTitle
- sortNo
- resourceId

### LearningTask（学习任务）
- id
- taskName
- taskType（REQUIRED/OPTIONAL/EXAM）
- startAt / endAt
- assigneeType（USER/ORG）
- status（INIT/ONGOING/FINISHED/EXPIRED）

### LearningProgress（学习进度）
- id
- userId
- courseId
- chapterId
- progressPercent
- learnedSeconds
- lastPosition
- version（乐观锁）

状态迁移：
- INIT -> ONGOING -> FINISHED
- ONGOING -> EXPIRED（超时）

## 3. AI 与知识域

### KnowledgeDoc（知识文档）
- id
- title
- docType（PDF/PPT/WORD/TEXT）
- sourcePath
- tags
- status

### DocChunk（文档切片）
- id
- docId
- chunkIndex
- chunkText
- embeddingVectorRef

### AiSession（AI 会话）
- id
- userId
- scene（QNA/SEARCH/RECOMMEND）
- question
- answer
- sourceRefs（JSON）
- costTokens
- createdAt

### UserProfileVector（用户画像向量）
- id
- userId
- vectorRef
- lastTrainedAt

## 4. 社区与积分域

### CommunityPost（社区帖子）
- id
- authorId
- title
- content
- postType
- likeCount
- commentCount

### PointsAccount（积分账户）
- id
- userId
- balance
- frozen
- version（乐观锁）

### PointsLedger（积分流水）
- id
- accountId
- bizType（LEARN/EXAM/REDEEM/ADJUST）
- bizId
- changeValue
- idempotencyKey
- createdAt

## 5. 后台配置与报表域

### PortalModuleConfig（门户模块配置）
- id
- moduleKey
- moduleName
- visible
- sortNo
- extJson

### LearningReportSnapshot（学习报表快照）
- id
- reportDate
- orgId
- learnedUsers
- avgLearnHours
- passRate
- activeRate

## 6. 关键关系

- Organization 1:N User
- User N:M Role
- Course 1:N CourseChapter
- User N:M Course（通过 LearningProgress）
- User 1:N AiSession
- KnowledgeDoc 1:N DocChunk
- User 1:1 PointsAccount
- PointsAccount 1:N PointsLedger

## 7. 校验规则（业务级）

- 学习进度写入必须带 `version`，版本冲突时重试或回退。
- 积分流水必须携带 `idempotencyKey`，禁止重复记账。
- AI 回答必须至少包含 1 条来源引用（无法引用时标记“无有效来源”）。
- 后台数据查询必须按 `dataScope` 进行组织隔离。
