
//var baseURL = "http://112.15.173.236/driver/";
var baseURL = "http://60.190.26.162/fleet-welive/";// http://www.bandlive.cn

(function($) {
	$.getUrlParam = function(name){
		var reg = new RegExp("(^|&)" + name + "=([^&]*)(&|$)");
		var r = window.location.search.substr(1).match(reg);

		if (r != null)
			return unescape(r[2]);
		return null;
	};
})(jQuery);
