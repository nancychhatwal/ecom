import { useEffect } from "react";
import { useDispatch } from "react-redux";
import { useSearchParams } from "react-router-dom";
import { fetchProducts } from "../store/actions";

const useProductFilter = ()=>{
 const [searchParams] = useSearchParams();
 const dispatch = useDispatch();

 useEffect(()=>
 {
    //pagination info
    const currentPage = searchParams.get("page") ? Number(searchParams.get("page")) : 1;
    const params = new URLSearchParams();
    const sortOrder = searchParams.get("sortby") || "asc";
    const keyword = searchParams.get("keyword") || null;
    const category = searchParams.get("category") || null;
    params.set("sortOrder",sortOrder);//the key should match with the name defined in @RequestParam in Spring Boot controller
    if(keyword)
    params.set("keyword",keyword);
    if(category)
    params.set("categoryName",category);
    params.set("sortByField","price");
    params.set("pageNumber",currentPage-1);
    params.set("pageSize",10);
    const queryString = params.toString();
    console.log("QUERY STRING->"+queryString);
    dispatch(fetchProducts(queryString));
 },
 [searchParams,dispatch]);
}
export default useProductFilter;