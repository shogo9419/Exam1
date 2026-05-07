<%-- 科目削除JSP --%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<c:import url="/common/base.jsp">
	<c:param name="title">得点管理システム</c:param>
	<c:param name="scripts"></c:param>
	<c:param name="content">
		<section>
			<h2 class="p-2 mb-3 bg-secondary bg-opacity-10">科目削除</h2>

			<form action="SubjectDeleteExecute.action" method="post">

				<p>「${subject_name}（${subject_cd}）」を削除しますか？</p>

				<input type="hidden" name="subject_cd" value="${subject_cd}" />
				<input type="hidden" name="subject_name" value="${subject_name}" />

				<div class="mb-3">
					<button type="submit" name="削除" class="btn btn-danger">削除</button>
				</div>

			</form>

			<div>
				<a href="SubjectList.action">戻る</a>
			</div>

		</section>
	</c:param>
</c:import>
