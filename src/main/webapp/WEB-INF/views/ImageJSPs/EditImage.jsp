<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ include file="/include/header.jsp"%>

<link rel="stylesheet" type="text/css"
	href="${pageContext.request.contextPath}/css/EditImage.css">

<div class="video-editor-container">
	<h2>Image Editor</h2>
	<%
	String imageFileName = request.getParameter("ImageFileName");
	if (imageFileName == null || imageFileName.isEmpty()) {
		out.println("<p>Error: No image file specified.</p>");
		return;
	}
	%>

	<div class="editor-wrapper">
		<!-- Image Preview -->
		<img id="imagePreview"
			src="${pageContext.request.contextPath}/image?name=<%= imageFileName %>"
			alt="Image Preview"
			style="max-width: 100%; display: block; margin: 10px auto;" />

		<!-- Canvas for Editing Preview -->
		<canvas id="editCanvas" style="border: 1px solid #ccc; display: none;"></canvas>

		<!-- Editing Controls -->
		<div class="edit-controls" id="editControls">
			<div class="control-group">
				<label>Crop (x, y, w, h):</label> <input type="number" id="cropX"
					min="0" value="0" placeholder="X"> <input type="number"
					id="cropY" min="0" value="0" placeholder="Y"> <input
					type="number" id="cropW" min="1" value="100" placeholder="Width">
				<input type="number" id="cropH" min="1" value="100"
					placeholder="Height">
				<button onclick="applyCrop()">Apply Crop</button>
			</div>

			<div class="control-group">
				<label>Brightness:</label> <input type="range" id="brightness"
					min="0" max="2" step="0.1" value="1">
				<button onclick="applyBrightness()">Apply Brightness</button>
			</div>

			<div class="control-group">
				<label>Rotate:</label> <select id="rotate">
					<option value="0">0°</option>
					<option value="90">90°</option>
					<option value="180">180°</option>
					<option value="270">270°</option>
				</select>
				<button onclick="applyRotate()">Apply Rotate</button>
			</div>

			<div class="control-group">
				<button onclick="undoEdit()">Undo</button>
				<button onclick="redoEdit()">Redo</button>
			</div>
			<div>
				<label>Saturation:</label><input type="range" id="saturation"
					min="0" max="2" step="0.1" value="1">
				<button onclick="applySaturation()">Apply Saturation</button>
			</div>
			<div>
				<label>Contrast:</label><input type="range" id="contrast" min="-100"
					max="100" value="0">
				<button onclick="applyContrast()">Apply Contrast</button>
			</div>
			<div>
				<label>Text:</label><input type="text" id="textInput"><br>
				<label>X:</label><input type="number" id="textX"><br> <label>Y:</label><input
					type="number" id="textY"><br> <label>Font
					Size:</label><input type="number" id="fontSize" value="24"><br>
				<label>Color:</label><input type="color" id="fontColor"
					value="#000000"><br>
				<button onclick="addText()">Add Text</button>

			</div>
			<div>
				<label>X:</label><input type="number" id="rectX" value="10">
				<label>Y:</label><input type="number" id="rectY" value="10"><br>
				<label>W:</label><input type="number" id="rectW" value="100">
				<label>H:</label><input type="number" id="rectH" value="50"><br>
				<label>Color:</label><input type="color" id="rectColor"
					value="#ff0000"><br>
				<button onclick="drawRectangle()">Draw Rectangle</button>

			</div>
			<div>
				<button onclick="flipHorizontal()">Flip Horizontal</button>
				<button onclick="flipVertical()">Flip Vertical</button>

			</div>
			<div>

				<button onclick="applySepia()">Apply Sepia</button>

			</div>

			<div>
				<button onclick="applyBlur()">Apply Blur</button>

			</div>
			<div>
				<button onclick="applyInvert()">Invert Colors</button>
			</div>
			<div>
				<button onclick="applyGrayscale()">Apply Grayscale</button>

			</div>


			<div class="control-group">
				<button onclick="saveEdits()">Save Image</button>
			</div>
		</div>
		<div id="editStatus">Initializing...</div>
	</div>
</div>

<script
	src="${pageContext.request.contextPath}/assets/js/imageEditorCanvas.js"
	onerror="document.getElementById('editStatus').textContent = 'Failed to load editor script.';"></script>

<%@ include file="/include/footer.jsp"%>
