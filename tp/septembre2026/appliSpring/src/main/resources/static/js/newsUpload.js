//************** SPECIF CRUD ********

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
	let image = (document.getElementById("inputImage")).value;

	document.getElementById("spanMsg").innerHTML="";
	let obj = { title : title,
		text : text,
		image : image
	};
	return obj;
}


function makeFetchPostWithUploadRequest(wsUrl,objectJson) {

	let formData = new FormData();

	formData.append('news', objectJson);
	formData.append('file', null);

	fetch(wsUrl, {
		method: 'POST',
		headers: {
			'Accept': 'application/json',
			'Content-Type': 'multipart/form-data'
		},
		body: formData
	})
		.then(function (response) {
			if (response.status != 201) {
				console.log("status="+response.status);
			} else {
				response.json().then(function (data) {
					console.log("response="+data)
				});
			}
		});
}