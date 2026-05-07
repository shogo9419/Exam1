<%-- 科目登録完了JSP --%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>

<c:import url="/common/base.jsp">
	<c:param name="title">得点管理システム</c:param>
	<c:param name="scripts"></c:param>
	<c:param name="content">
		<section>
			<h2 class="p-2 mb-3 bg-secondary bg-opacity-10">科目登録完了</h2>

			<p class="p-2 mb-3 bg-success bg-opacity-25 text-center">登録が完了しました</p>

			<div>
				<a href="SubjectCreate.action">戻る</a>
				<a href="SubjectList.action">科目一覧</a>
			</div>

		</section>
	</c:param>
</c:import>
