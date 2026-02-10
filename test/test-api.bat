@echo off
REM Spring Boot MySQL & Redis Demo API测试脚本（Windows版本）
set BASE_URL=http://localhost:8082

echo === Spring Boot MySQL & Redis Demo API测试 ===
echo 基础URL: %BASE_URL%
echo.

REM 1. 检查应用状态
echo 1. 检查应用状态:
curl -s "%BASE_URL%/status" | python -m json.tool
echo.

REM 2. 查看API文档
echo 2. 查看API文档:
curl -s "%BASE_URL%/api/docs" | python -c "import sys,json; print(json.dumps(json.load(sys.stdin), indent=2, ensure_ascii=False))"
echo.

REM 3. MyBatis Plus基本操作演示
echo 3. MyBatis Plus基本操作演示:
curl -s "%BASE_URL%/api/demo/mybatis/basic" | python -c "import sys,json; print(json.dumps(json.load(sys.stdin), indent=2, ensure_ascii=False))"
echo.

REM 4. MyBatis Plus高级操作演示
echo 4. MyBatis Plus高级操作演示:
curl -s "%BASE_URL%/api/demo/mybatis/advanced" | python -c "import sys,json; print(json.dumps(json.load(sys.stdin), indent=2, ensure_ascii=False))"
echo.

REM 5. Redis基本操作演示
echo 5. Redis基本操作演示:
curl -s "%BASE_URL%/api/demo/redis/basic" | python -c "import sys,json; print(json.dumps(json.load(sys.stdin), indent=2, ensure_ascii=False))"
echo.

REM 6. Redis服务操作演示
echo 6. Redis服务操作演示:
curl -s "%BASE_URL%/api/demo/redis/service" | python -c "import sys,json; print(json.dumps(json.load(sys.stdin), indent=2, ensure_ascii=False))"
echo.

REM 7. 性能对比
echo 7. 性能对比:
curl -s "%BASE_URL%/api/demo/performance" | python -c "import sys,json; print(json.dumps(json.load(sys.stdin), indent=2, ensure_ascii=False))"
echo.

REM 8. XML Mapper复杂查询演示
echo 8. XML Mapper复杂查询演示:
curl -s -X POST "%BASE_URL%/api/xml-mapper/complex-query" -H "Content-Type: application/json" -d "{\"username\":\"test\",\"email\":\"example\"}" | python -c "import sys,json; print(json.dumps(json.load(sys.stdin), indent=2, ensure_ascii=False))"
echo.

REM 9. XML Mapper批量操作演示
echo 9. XML Mapper批量操作演示:
curl -s -X POST "%BASE_URL%/api/xml-mapper/batch-operations" | python -c "import sys,json; print(json.dumps(json.load(sys.stdin), indent=2, ensure_ascii=False))"
echo.

REM 10. XML Mapper统计查询演示
echo 10. XML Mapper统计查询演示:
curl -s "%BASE_URL%/api/xml-mapper/stats" | python -c "import sys,json; print(json.dumps(json.load(sys.stdin), indent=2, ensure_ascii=False))"
echo.

REM 11. 清理测试数据
echo 11. 清理测试数据:
curl -s -X DELETE "%BASE_URL%/api/demo/cleanup" | python -c "import sys,json; print(json.dumps(json.load(sys.stdin), indent=2, ensure_ascii=False))"
echo.

echo === 测试完成 ===
echo 更多API端点请访问: %BASE_URL%/api/docs
