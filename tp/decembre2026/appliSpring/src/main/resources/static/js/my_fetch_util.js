
/*
En cours de mise au point , à continuer
objectif: remplacer my_ajax_util (xhr) par my_fetch_util avec mêmes fonctionnalités
          puis (dans une seconde phase) encore améliorer/moderniser...
 */

function errCallBackWithDefault(errCallback,err){
	if(err==null || err==""){
		switch(err.status){
			case 401:
				err= "401/Unauthorized (no authentication (ex: no token))";
			case 403:
				err= "403/Forbidden (not enough access)";
			case 500:
				err= "500/Internal Server Error";
		}
	}
	errCallback(err);
}

//200,204,201 ???

function headersWithAuthToken(isSendingJson){
	let authToken = sessionStorage.getItem("authToken");
	h= isSendingJson?{'Content-Type': 'application/json'}:{};
	if(authToken!=null && authToken!="" && authToken!="null")
		h["Authorization"] = "Bearer " + authToken
	return h;
}

function makeAjaxGetRequest(url, callback, errCallback) {
	fetch(url , { headers : headersWithAuthToken(false) })
		.then((response)=> response.json())
		.then(jsData => { console.log("data=" + JSON.stringify(jsData));
			callback(JSON.stringify(jsData));})
		.catch(err => errCallBackWithDefault(errCallback,err));
}

function makeAjaxDeleteRequest(url, callback, errCallback) {
	fetch(url , { headers : headersWithAuthToken(false),
	                  method: "DELETE"})
		.then((response)=> (response.status!=204)?response.json():{responseStatus:204})
		.then(jsData => { console.log("data=" + JSON.stringify(jsData));
			callback(JSON.stringify(jsData));})
		.catch(err => errCallBackWithDefault(errCallback,err));
}
function makeAjaxPostRequest(url, jsonData, callback, errCallback) {
	fetch(url , { headers : headersWithAuthToken(true) ,
		    			method : "POST" , body : jsonData
	                 })
		.then((response)=> response.json())
		.then(jsData => { console.log("data=" + JSON.stringify(jsData));
			callback(JSON.stringify(jsData));})
		.catch(err => errCallBackWithDefault(errCallback,err));
}
function makeAjaxPutRequest(url, jsonData, callback, errCallback) {
	fetch(url , { headers : headersWithAuthToken(true) ,
		method : "PUT" , body : jsonData
	})
		.then((response)=> (response.status!=204)?response.json():{responseStatus:204})
		.then(jsData => { console.log("data=" + JSON.stringify(jsData));
			callback(JSON.stringify(jsData));})
		.catch(err => errCallBackWithDefault(errCallback,err));
}