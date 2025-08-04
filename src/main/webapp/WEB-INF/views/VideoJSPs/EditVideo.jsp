<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ include file="/include/header.jsp" %>
<link rel="stylesheet" type="text/css"
	href="${pageContext.request.contextPath}/css/Editvideo.css">
<div class="video-editor-container">
    <h2>Video Editor</h2>

    <%
        String videoFileName = request.getParameter("videoFileName");
        if (videoFileName == null || videoFileName.isEmpty()) {
            out.println("<p>Error: No video file specified.</p>");
            return;
        }
    %>

    <div class="editor-wrapper">
        <!-- Video Player -->
        <video id="videoPlayer" width="100%" height="auto" controls class="video-js vjs-default-skin">
            <source src="${pageContext.request.contextPath}/video?name=<%= videoFileName %>" type="video/mp4">
        </video>

        <!-- Canvas (hidden by default) -->
        <canvas id="editCanvas" width="640" height="360" style="display: none;"></canvas>

        <!-- FFmpeg Status -->
        <div id="ffmpegStatus" class="edit-status">Loading FFmpeg...</div>

        <!-- Edit Controls -->
       <div class="edit-controls" id="editControls">
            
            <!-- Trim -->
            <div class="control-group">
                <h3>Trim</h3>
                <label>Trim Start (seconds):</label>
                <input type="number" id="trimStart" step="0.1">
                <label>Trim End (seconds):</label>
                <input type="number" id="trimEnd" step="0.1">
                <button onclick="applyTrim()">Apply Trim</button>
            </div>

            <!-- Crop -->
            <div class="control-group">
                <h3>Crop</h3>
                <label>Crop X:</label><input type="number" id="cropX">
                <label>Crop Y:</label><input type="number" id="cropY">
                <label>Width:</label><input type="number" id="cropW">
                <label>Height:</label><input type="number" id="cropH">
                <button onclick="applyCrop()">Apply Crop</button>
            </div>

            <!-- Effects -->
            <div class="control-group">
                <h3>Effects</h3>
                <label>Brightness:</label><input type="number" id="brightness" step="0.1">
                <label>Contrast:</label><input type="number" id="contrast" step="0.1">
                <label>Saturation:</label><input type="number" id="saturation" step="0.1">
                <button onclick="applyContrast()">Apply Contrast</button>
                <button onclick="applySaturation()">Apply Saturation</button>

                <label>Grayscale:</label>
                <input type="checkbox" id="grayscale">
                <button onclick="applyGrayscale()">Apply Grayscale</button>

                <label>Rotate (degrees):</label>
                <input type="number" id="rotate">
                
                

                <label>Speed (e.g., 1.5x):</label>
                <input type="number" id="speed" step="0.1">
                <button onclick="applySpeed()">Apply Speed</button>

                <label>Filter:</label>
                <select id="filter">
                    <option value="">None</option>
                    <option value="blur">Blur</option>
                    <option value="sharpen">Sharpen</option>
                </select>
                <button onclick="applyFilter()">Apply Filter</button>
            </div>

            <!-- Final Buttons -->
            <div class="control-group">
                <h3>Final Actions</h3>
                <button onclick="muteAudio()">Mute Audio</button>
                <input type="text" id="videoFileName" placeholder="Enter filename" />
                  <button onclick="saveEdits()">Download Video</button>

               
            </div>
        </div>
    </div>
</div>

<!-- External Libraries -->
<link href="https://unpkg.com/video.js/dist/video-js.min.css" rel="stylesheet">
<script src="https://unpkg.com/video.js/dist/video.min.js"></script>
<script src="https://unpkg.com/@ffmpeg/ffmpeg@0.11.6/dist/ffmpeg.min.js"></script>
<script src="${pageContext.request.contextPath}/assets/js/video.js"></script>

<%@ include file="/include/footer.jsp" %>
