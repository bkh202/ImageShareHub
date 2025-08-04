const { createFFmpeg, fetchFile } = FFmpeg;
let ffmpeg = null;
let editStates = [];
let currentStateIndex = -1;
let isProcessing = false;
const video = document.getElementById('videoPlayer');
const canvas = document.getElementById('editCanvas');
const ctx = canvas.getContext('2d');
const ffmpegStatus = document.getElementById('ffmpegStatus');
const editControls = document.getElementById('editControls');

async function initializeFFmpeg() {
    try {
        if (typeof SharedArrayBuffer === 'undefined') {
            throw new Error('SharedArrayBuffer is not supported. Ensure the server is configured with Cross-Origin-Opener-Policy: same-origin and Cross-Origin-Embedder-Policy: require-corp headers.');
        }
        ffmpeg = createFFmpeg({ log: true });
        await ffmpeg.load();
        ffmpegStatus.textContent = 'FFmpeg loaded successfully!';
        editControls.style.opacity = '1';
        editControls.style.pointerEvents = 'auto';
    } catch (error) {
        ffmpegStatus.textContent = 'Failed to load FFmpeg: ' + error.message + ' Contact support for assistance.';
        console.error(error);
        editControls.style.opacity = '0.5';
        editControls.style.pointerEvents = 'none';
    }
}

initializeFFmpeg();

function saveState() {
    const state = {
        trimStart: parseFloat(document.getElementById('trimStart').value),
        trimEnd: parseFloat(document.getElementById('trimEnd').value),
        crop: {
            x: parseInt(document.getElementById('cropX').value),
            y: parseInt(document.getElementById('cropY').value),
            w: parseInt(document.getElementById('cropW').value),
            h: parseInt(document.getElementById('cropH').value)
        },
        brightness: parseFloat(document.getElementById('brightness').value),
        contrast: parseFloat(document.getElementById('contrast').value),
        saturation: parseFloat(document.getElementById('saturation').value),
        grayscale: document.getElementById('grayscale').checked,
        rotate: parseInt(document.getElementById('rotate').value),
        speed: parseFloat(document.getElementById('speed').value),
        filter: document.getElementById('filter').value // For example: 'blur', 'sharpen'
    };
    editStates = editStates.slice(0, currentStateIndex + 1);
    editStates.push(state);
    currentStateIndex++;
}

async function applyTrim() {
    if (!ffmpeg) {
        alert('FFmpeg is not initialized. Please refresh the page or contact support.');
        return;
    }
    const trimStart = parseFloat(document.getElementById('trimStart').value);
    const trimEnd = parseFloat(document.getElementById('trimEnd').value);
    const duration = trimEnd - trimStart;

    try {
        const videoUrl = video.querySelector('source').src;
        ffmpeg.FS('writeFile', 'input.mp4', await fetchFile(videoUrl));
        await ffmpeg.run('-i', 'input.mp4', '-ss', `${trimStart}`, '-t', `${duration}`, '-c', 'copy', 'output.mp4');
        const data = ffmpeg.FS('readFile', 'output.mp4');
        const blob = new Blob([data.buffer], { type: 'video/mp4' });
        video.src = URL.createObjectURL(blob);
        saveState();
    } catch (error) {
        console.error('Trim error:', error);
        alert('Failed to apply trim: ' + error.message);
    }
}



async function applyRotation() {
    if (!ffmpeg || isProcessing) {
        alert('FFmpeg is busy or not initialized.');
        return;
    }

    isProcessing = true;

    const degrees = parseInt(document.getElementById('rotate').value);
    let transposeFilter = '';

    if (degrees === 90) transposeFilter = 'transpose=1';
    else if (degrees === 180) transposeFilter = 'hflip,vflip';
    else if (degrees === 270) transposeFilter = 'transpose=2';
    else {
        alert('Only 90, 180, 270 degree rotation supported currently.');
        isProcessing = false;
        return;
    }

    try {
        const videoUrl = video.querySelector('source').src;
        ffmpeg.FS('writeFile', 'input.mp4', await fetchFile(videoUrl));
        await ffmpeg.run('-i', 'input.mp4', '-vf', transposeFilter, 'output.mp4');
        const data = ffmpeg.FS('readFile', 'output.mp4');
        const blob = new Blob([data.buffer], { type: 'video/mp4' });
        video.src = URL.createObjectURL(blob);
        saveState();
    } catch (error) {
        console.error('Rotate error:', error);
        alert('Failed to rotate video: ' + error.message);
    } finally {
        isProcessing = false;
    }
}

// Crop, Brightness, Rotate, etc. functions remain same.

async function applyContrast() {
    if (!ffmpeg || isProcessing) {
        alert('FFmpeg is busy or not initialized.');
        return;
    }

    isProcessing = true;
    const contrast = parseFloat(document.getElementById('contrast').value);

    try {
        const videoUrl = video.querySelector('source').src;
        ffmpeg.FS('writeFile', 'input.mp4', await fetchFile(videoUrl));
        await ffmpeg.run('-i', 'input.mp4', '-vf', `eq=contrast=${contrast}`, 'output.mp4');
        const data = ffmpeg.FS('readFile', 'output.mp4');
        const blob = new Blob([data.buffer], { type: 'video/mp4' });
        video.src = URL.createObjectURL(blob);
        saveState();
    } catch (error) {
        console.error('Contrast error:', error);
        alert('Failed to apply contrast: ' + error.message);
    } finally {
        isProcessing = false;
    }
}

async function applySaturation() {
    if (!ffmpeg || isProcessing) {
        alert('FFmpeg is busy or not initialized.');
        return;
    }

    isProcessing = true;
    const saturation = parseFloat(document.getElementById('saturation').value);

    try {
        const videoUrl = video.querySelector('source').src;
        ffmpeg.FS('writeFile', 'input.mp4', await fetchFile(videoUrl));
        await ffmpeg.run('-i', 'input.mp4', '-vf', `eq=saturation=${saturation}`, 'output.mp4');
        const data = ffmpeg.FS('readFile', 'output.mp4');
        const blob = new Blob([data.buffer], { type: 'video/mp4' });
        video.src = URL.createObjectURL(blob);
        saveState();
    } catch (error) {
        console.error('Saturation error:', error);
        alert('Failed to apply saturation: ' + error.message);
    } finally {
        isProcessing = false;
    }
}

async function applyGrayscale() {
    if (!ffmpeg || isProcessing) {
        alert('FFmpeg is busy or not initialized.');
        return;
    }

    isProcessing = true;

    try {
        const videoUrl = video.querySelector('source').src;
        ffmpeg.FS('writeFile', 'input.mp4', await fetchFile(videoUrl));
        await ffmpeg.run('-i', 'input.mp4', '-vf', 'hue=s=0', 'output.mp4'); // Convert to grayscale
        const data = ffmpeg.FS('readFile', 'output.mp4');
        const blob = new Blob([data.buffer], { type: 'video/mp4' });
        video.src = URL.createObjectURL(blob);
        saveState();
    } catch (error) {
        console.error('Grayscale error:', error);
        alert('Failed to apply grayscale: ' + error.message);
    } finally {
        isProcessing = false;
    }
}

async function applyFilter() {
    if (!ffmpeg || isProcessing) {
        alert('FFmpeg is busy or not initialized.');
        return;
    }

    isProcessing = true;
    const filter = document.getElementById('filter').value; // e.g., 'blur', 'sharpen'

    try {
        const videoUrl = video.querySelector('source').src;
        ffmpeg.FS('writeFile', 'input.mp4', await fetchFile(videoUrl));
        let filterOption = '';
        
        if (filter === 'blur') {
            filterOption = 'gblur=sigma=10';
        } else if (filter === 'sharpen') {
            filterOption = 'unsharp=luma_msize_x=7:luma_msize_y=7:luma_amount=1.5';
        }

        await ffmpeg.run('-i', 'input.mp4', '-vf', filterOption, 'output.mp4');
        const data = ffmpeg.FS('readFile', 'output.mp4');
        const blob = new Blob([data.buffer], { type: 'video/mp4' });
        video.src = URL.createObjectURL(blob);
        saveState();
    } catch (error) {
        console.error('Filter error:', error);
        alert('Failed to apply filter: ' + error.message);
    } finally {
        isProcessing = false;
    }
}

async function applySpeed() {
    if (!ffmpeg || isProcessing) {
        alert('FFmpeg is busy or not initialized.');
        return;
    }

    isProcessing = true;
    const speed = parseFloat(document.getElementById('speed').value); // Speed factor, e.g., 1.5 for 1.5x speed

    try {
        const videoUrl = video.querySelector('source').src;
        ffmpeg.FS('writeFile', 'input.mp4', await fetchFile(videoUrl));
        await ffmpeg.run('-i', 'input.mp4', '-filter:v', `setpts=${1 / speed}*PTS`, 'output.mp4');
        const data = ffmpeg.FS('readFile', 'output.mp4');
        const blob = new Blob([data.buffer], { type: 'video/mp4' });
        video.src = URL.createObjectURL(blob);
        saveState();
    } catch (error) {
        console.error('Speed error:', error);
        alert('Failed to apply speed: ' + error.message);
    } finally {
        isProcessing = false;
    }
}

// Audio Muting
async function muteAudio() {
    if (!ffmpeg || isProcessing) {
        alert('FFmpeg is busy or not initialized.');
        return;
    }

    isProcessing = true;

    try {
        const videoUrl = video.querySelector('source').src;
        ffmpeg.FS('writeFile', 'input.mp4', await fetchFile(videoUrl));
        await ffmpeg.run('-i', 'input.mp4', '-an', 'output.mp4'); // Mute audio
        const data = ffmpeg.FS('readFile', 'output.mp4');
        const blob = new Blob([data.buffer], { type: 'video/mp4' });
        video.src = URL.createObjectURL(blob);
        saveState();
    } catch (error) {
        console.error('Mute error:', error);
        alert('Failed to mute audio: ' + error.message);
    } finally {
        isProcessing = false;
    }
}

async function saveEdits() {
    if (!ffmpeg || !ffmpeg.isLoaded()) {
        alert('FFmpeg is not initialized. Please refresh the page.');
        return;
    }

    const fileNameInput = document.getElementById('videoFileName').value.trim();
    const fileName = fileNameInput ? fileNameInput + '.mp4' : 'edited_video.mp4';

    try {
        const data = ffmpeg.FS('readFile', 'output.mp4');
        const blob = new Blob([data.buffer], { type: 'video/mp4' });

        const url = URL.createObjectURL(blob);
        const a = document.createElement('a');
        a.href = url;
        a.download = fileName;
        a.click();
        URL.revokeObjectURL(url);
        alert('Video downloaded successfully!');
    } catch (error) {
        console.error('Error saving video:', error);
        alert('Failed to save video.');
    }
}
