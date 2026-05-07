<%-- 学生登録JSP --%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<c:import url="/common/base.jsp">
	<c:param name="title">
		得点管理システム
	</c:param>

	<c:param name="scripts"></c:param>

	<c:param name="content">
		<section>
			<h2 class="p-2 mb-3 bg-secondary bg-opacity-10">学生情報登録</h2>

			<form action="StudentCreateExecute.action" method="post">

				<div class="mb-3">
					<label class="form-label">入学年度</label>
					<select name="ent_year" class="form-select">
						<option value="">--------</option>
						<c:forEach var="year" items="${ent_year_set}">
							<option value="${year}" <c:if test="${year==ent_year}">selected</c:if>>${year}</option>
						</c:forEach>
					</select>
				</div>

				<div class="mb-3">
					<label class="form-label">学生番号</label>
					<input type="text" name="no" value="${no}" maxlength="10"
						placeholder="学生番号を入力してください" required class="form-control" />
				</div>

				<div class="mb-3">
					<label class="form-label">氏名</label>
					<input type="text" name="name" value="${name}" maxlength="30"
						placeholder="氏名を入力してください" required class="form-control" />
				</div>

				<div class="mb-3">
					<label class="form-label">クラス</label>
					<select name="class_num" class="form-select">
						<c:forEach var="num" items="${class_num_set}">
							<option value="${num}" <c:if test="${num==class_num}">selected</c:if>>${num}</option>
						</c:forEach>
					</select>
				</div>

				<div class="mb-3">
					<button type="submit" name="end" class="btn btn-secondary">登録して終了</button>
				</div>

			</form>

			<div>
				<a href="StudentList.action">戻る</a>
			</div>

		</section>
	</c:param>
</c:import>
