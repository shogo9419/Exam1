<%-- 学生変更JSP --%>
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
			<h2 class="p-2 mb-3 bg-secondary bg-opacity-10">学生変更</h2>

			<form action="StudentUpdateExecute.action" method="post">

				<div class="mb-3">
					<label class="form-label">入学年度</label>
					<input type="text" name="ent_year" value="${ent_year}"
						class="form-control" readonly />
				</div>

				<div class="mb-3">
					<label class="form-label">学生番号</label>
					<input type="text" name="no" value="${no}"
						class="form-control" readonly />
				</div>

				<div class="mb-3">
					<label class="form-label">氏名</label>
					<input type="text" name="name" value="${name}" maxlength="30"
						required class="form-control" />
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
					<label class="form-label">在学中</label>
					<input type="checkbox" name="is_attend"
						<c:if test="${is_attend}">checked</c:if> />
				</div>

				<div class="mb-3">
					<button type="submit" name="login" class="btn btn-secondary">変更</button>
				</div>

			</form>

			<div>
				<a href="StudentList.action">戻る</a>
			</div>

		</section>
	</c:param>
</c:import>
