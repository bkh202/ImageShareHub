const image = document.getElementById('imagePreview');
const canvas = document.getElementById('editCanvas');
const ctx = canvas.getContext('2d');
const editStatus = document.getElementById('editStatus');

let editStates = [];
let currentStateIndex = -1;

let img = new Image();
img.crossOrigin = "anonymous";
img.src = image.src;

img.onload = () => {
    canvas.width = img.width;
    canvas.height = img.height;
    ctx.drawImage(img, 0, 0);
    canvas.style.display = 'block';
    image.style.display = 'none';
    saveState();
    editStatus.textContent = 'Editor Ready';
};

function saveState() {
    const dataUrl = canvas.toDataURL();
    editStates = editStates.slice(0, currentStateIndex + 1);
    editStates.push(dataUrl);
    currentStateIndex++;
}

function restoreState(index) {
    const state = editStates[index];
    let tempImg = new Image();
    tempImg.src = state;
    tempImg.onload = () => {
        ctx.clearRect(0, 0, canvas.width, canvas.height);
        canvas.width = tempImg.width;
        canvas.height = tempImg.height;
        ctx.drawImage(tempImg, 0, 0);
    };
}

function undoEdit() {
    if (currentStateIndex > 0) {
        currentStateIndex--;
        restoreState(currentStateIndex);
    }
}

function redoEdit() {
    if (currentStateIndex < editStates.length - 1) {
        currentStateIndex++;
        restoreState(currentStateIndex);
    }
}

function applyCrop() {
    const x = parseInt(document.getElementById('cropX').value);
    const y = parseInt(document.getElementById('cropY').value);
    const w = parseInt(document.getElementById('cropW').value);
    const h = parseInt(document.getElementById('cropH').value);

    const cropped = ctx.getImageData(x, y, w, h);
    canvas.width = w;
    canvas.height = h;
    ctx.putImageData(cropped, 0, 0);
    saveState();
}

function applyBrightness() {
    const brightness = parseFloat(document.getElementById('brightness').value);

    let imgData = ctx.getImageData(0, 0, canvas.width, canvas.height);
    for (let i = 0; i < imgData.data.length; i += 4) {
        imgData.data[i] *= brightness;     // R
        imgData.data[i + 1] *= brightness; // G
        imgData.data[i + 2] *= brightness; // B
    }
    ctx.putImageData(imgData, 0, 0);
    saveState();
}
function applyContrast() {
    const contrast = parseFloat(document.getElementById('contrast').value);

    let imgData = ctx.getImageData(0, 0, canvas.width, canvas.height);
    let factor = (259 * (contrast + 255)) / (255 * (259 - contrast));

    for (let i = 0; i < imgData.data.length; i += 4) {
        imgData.data[i] = factor * (imgData.data[i] - 128) + 128;       // R
        imgData.data[i + 1] = factor * (imgData.data[i + 1] - 128) + 128; // G
        imgData.data[i + 2] = factor * (imgData.data[i + 2] - 128) + 128; // B
    }
    ctx.putImageData(imgData, 0, 0);
    saveState();
}
function addText() {
    const text = document.getElementById('textInput').value;
    const x = parseInt(document.getElementById('textX').value);
    const y = parseInt(document.getElementById('textY').value);
    const fontSize = parseInt(document.getElementById('fontSize').value);
    const color = document.getElementById('fontColor').value;

    ctx.font = `${fontSize}px Arial`;
    ctx.fillStyle = color;
    ctx.fillText(text, x, y);
    saveState();
}
function applySaturation() {
    const saturation = parseFloat(document.getElementById('saturation').value);

    let imgData = ctx.getImageData(0, 0, canvas.width, canvas.height);

    for (let i = 0; i < imgData.data.length; i += 4) {
        let r = imgData.data[i];
        let g = imgData.data[i + 1];
        let b = imgData.data[i + 2];

        let gray = 0.2989 * r + 0.587 * g + 0.114 * b;

        imgData.data[i] = gray + (r - gray) * saturation;
        imgData.data[i + 1] = gray + (g - gray) * saturation;
        imgData.data[i + 2] = gray + (b - gray) * saturation;
    }
    ctx.putImageData(imgData, 0, 0);
    saveState();
}
function flipHorizontal() {
    const tempCanvas = document.createElement('canvas');
    const tempCtx = tempCanvas.getContext('2d');
    tempCanvas.width = canvas.width;
    tempCanvas.height = canvas.height;
    tempCtx.translate(canvas.width, 0);
    tempCtx.scale(-1, 1);
    tempCtx.drawImage(canvas, 0, 0);
    ctx.clearRect(0, 0, canvas.width, canvas.height);
    ctx.drawImage(tempCanvas, 0, 0);
    saveState();
}

function flipVertical() {
    const tempCanvas = document.createElement('canvas');
    const tempCtx = tempCanvas.getContext('2d');
    tempCanvas.width = canvas.width;
    tempCanvas.height = canvas.height;
    tempCtx.translate(0, canvas.height);
    tempCtx.scale(1, -1);
    tempCtx.drawImage(canvas, 0, 0);
    ctx.clearRect(0, 0, canvas.width, canvas.height);
    ctx.drawImage(tempCanvas, 0, 0);
    saveState();
}

function drawRectangle() {
    const x = parseInt(document.getElementById('rectX').value);
    const y = parseInt(document.getElementById('rectY').value);
    const w = parseInt(document.getElementById('rectW').value);
    const h = parseInt(document.getElementById('rectH').value);
    const color = document.getElementById('rectColor').value;
    ctx.strokeStyle = color;
    ctx.lineWidth = 3;
    ctx.strokeRect(x, y, w, h);
    saveState();
}

function applySepia() {
    let imgData = ctx.getImageData(0, 0, canvas.width, canvas.height);
    for (let i = 0; i < imgData.data.length; i += 4) {
        let r = imgData.data[i];
        let g = imgData.data[i + 1];
        let b = imgData.data[i + 2];
        imgData.data[i]     = (r * .393) + (g *.769) + (b * .189);
        imgData.data[i + 1] = (r * .349) + (g *.686) + (b * .168);
        imgData.data[i + 2] = (r * .272) + (g *.534) + (b * .131);
    }
    ctx.putImageData(imgData, 0, 0);
    saveState();
}

function applyBlur() {
    ctx.filter = 'blur(2px)';
    ctx.drawImage(canvas, 0, 0);
    ctx.filter = 'none';
    saveState();
}

function applyInvert() {
    let imgData = ctx.getImageData(0, 0, canvas.width, canvas.height);
    for (let i = 0; i < imgData.data.length; i += 4) {
        imgData.data[i]     = 255 - imgData.data[i];     // R
        imgData.data[i + 1] = 255 - imgData.data[i + 1]; // G
        imgData.data[i + 2] = 255 - imgData.data[i + 2]; // B
    }
    ctx.putImageData(imgData, 0, 0);
    saveState();
}

function applyGrayscale() {
    let imgData = ctx.getImageData(0, 0, canvas.width, canvas.height);
    for (let i = 0; i < imgData.data.length; i += 4) {
        let avg = (imgData.data[i] + imgData.data[i + 1] + imgData.data[i + 2]) / 3;
        imgData.data[i] = imgData.data[i + 1] = imgData.data[i + 2] = avg;
    }
    ctx.putImageData(imgData, 0, 0);
    saveState();
}


function applyRotate() {
    const angle = parseInt(document.getElementById('rotate').value);
    const radians = (angle * Math.PI) / 180;

    const tempCanvas = document.createElement('canvas');
    const tempCtx = tempCanvas.getContext('2d');

    if (angle === 90 || angle === 270) {
        tempCanvas.width = canvas.height;
        tempCanvas.height = canvas.width;
    } else {
        tempCanvas.width = canvas.width;
        tempCanvas.height = canvas.height;
    }

    tempCtx.translate(tempCanvas.width / 2, tempCanvas.height / 2);
    tempCtx.rotate(radians);
    tempCtx.drawImage(canvas, -canvas.width / 2, -canvas.height / 2);

    canvas.width = tempCanvas.width;
    canvas.height = tempCanvas.height;
    ctx.clearRect(0, 0, canvas.width, canvas.height);
    ctx.drawImage(tempCanvas, 0, 0);
    saveState();
}

function saveEdits() {
    const link = document.createElement('a');
    link.download = 'edited_image.png';
    link.href = canvas.toDataURL();
    link.click();
}
