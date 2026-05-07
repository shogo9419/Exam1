<%-- 科目変更JSP --%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<c:import url="/common/base.jsp">
	<c:param name="title">得点管理システム</c:param>
	<c:param name="scripts"></c:param>
	<c:param name="content">
		<section>
			<h2 class="p-2 mb-3 bg-secondary bg-opacity-10">科目変更</h2>

			<form action="SubjectUpdateExecute.action" method="post">

				<div class="mb-3">
					<label class="form-label">科目コード</label>
					<input type="text" name="cd" value="${cd}"
						class="form-control" readonly />
				</div>

				<div class="mb-3">
					<label class="form-label">科目名</label>
					<input type="text" name="name" value="${name}" maxlength="20"
						required class="form-control" />
				</div>

				<div class="mb-3">
					<button type="submit" class="btn btn-secondary">変更</button>
				</div>

			</form>

			<div>
				<a href="SubjectList.action">戻る</a>
			</div>

		</section>
	</c:param>
</c:import>
