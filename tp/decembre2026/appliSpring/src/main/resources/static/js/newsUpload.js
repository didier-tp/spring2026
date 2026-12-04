
window.onload=function(){
	(document.getElementById("btnUpload"))
		.addEventListener("click",postNews);
}

function postNews(){
	let objectJs = objectFromInput();
	let objectJson = JSON.stringify(objectJs) ;
	console.log("objectJson="+objectJson);
	let wsUrl = "./rest/api-bank/v1/news/upload";
	makeFetchPostWithUploadRequest(wsUrl,objectJson);
}

function objectFromInput(){
	let title = (document.getElementById("inputTitle")).value;
	let text = (document.getElementById("inputText")).value;

	let imageFileInput = document.getElementById("imageFile");
	let f = null;
	let fileName = "?";
	try{
		f= imageFileInput.files[0];
	}catch(err){
		console.log("err="+err)
	}

	if(f){
		fileName = f.name;
	}

	document.getElementById("spanMsg").innerHTML="";
	let obj = { title : title,
		text : text,
		image : fileName
	};
	return obj;
}


function makeFetchPostWithUploadRequest(wsUrl,objectJson) {

	let formData = new FormData();

	formData.append('news',
		new Blob([objectJson] , {type: "application/json"})
	);
	let imageFileInput = document.getElementById("imageFile");
	formData.append('imageFile', imageFileInput.files[0]);

	fetch(wsUrl, {
		method: 'POST',
		// Laissez le navigateur définir lui-même le Content-Type (multipart/form-data )et la boundary
		body: formData
	})
		.then(function (response) {
			if (response.status != 201) {
				console.log("status="+response.status);
			} else {
				response.json().then(function (data) {
					console.log("response="+JSON.stringify(data))
				});
			}
		});
}