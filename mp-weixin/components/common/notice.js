(global["webpackJsonp"]=global["webpackJsonp"]||[]).push([["components/common/notice"],{"0e63":function(t,n,e){"use strict";var i=e("8a1f"),a=e.n(i);a.a},5951:function(t,n,e){"use strict";e.d(n,"b",(function(){return a})),e.d(n,"c",(function(){return r})),e.d(n,"a",(function(){return i}));var i={tnNoticeBar:function(){return Promise.all([e.e("common/vendor"),e.e("tuniao-ui/components/tn-notice-bar/tn-notice-bar")]).then(e.bind(null,"ad8d"))}},a=function(){var t=this.$createElement,n=(this._self._c,this.dataList.length);this.$mp.data=Object.assign({},{$root:{g0:n}})},r=[]},"6a8b":function(t,n,e){"use strict";e.r(n);var i=e("7ddf"),a=e.n(i);for(var r in i)["default"].indexOf(r)<0&&function(t){e.d(n,t,(function(){return i[t]}))}(r);n["default"]=a.a},"7ddf":function(t,n,e){"use strict";Object.defineProperty(n,"__esModule",{value:!0}),n.default=void 0;n.default={props:{list:{type:Array,default:function(){return[]}},vm:{type:Object,default:function(){return{img:"img",title:"title"}}}},data:function(){return{dataList:[]}},watch:{list:function(t){var n=this;this.dataList=t.map((function(t){return t[n.vm.title]}))}},created:function(){var t=this;this.dataList=this.list.map((function(n){return n[t.vm.title]}))},methods:{}}},"7f48":function(t,n,e){"use strict";e.r(n);var i=e("5951"),a=e("6a8b");for(var r in a)["default"].indexOf(r)<0&&function(t){e.d(n,t,(function(){return a[t]}))}(r);e("0e63");var u=e("f0c5"),o=Object(u["a"])(a["default"],i["b"],i["c"],!1,null,"9e972048",null,!1,i["a"],void 0);n["default"]=o.exports},"8a1f":function(t,n,e){}}]);
;(global["webpackJsonp"] = global["webpackJsonp"] || []).push([
    'components/common/notice-create-component',
    {
        'components/common/notice-create-component':(function(module, exports, __webpack_require__){
            __webpack_require__('543d')['createComponent'](__webpack_require__("7f48"))
        })
    },
    [['components/common/notice-create-component']]
]);
