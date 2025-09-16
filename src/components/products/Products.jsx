import { FaExclamationTriangle } from "react-icons/fa";
import ProductCard from "../shared/ProductCard";
import { useDispatch, useSelector } from "react-redux";
import { useEffect } from "react";
import { fetchCategories } from "../../store/actions";
import useProductFilter from "../../hooks/useProductFilter";
import Filter from './Filter'
import Loader from "../shared/Loader";
import PaginationComp from "../shared/PaginationComp";
const Products=()=>{
    const{isLoading,error}=useSelector(state=>state.errors);//getting it from the redux store
    const {products,categories,pagination}=useSelector(state=>state.products);
    const dispatch=useDispatch();
    useProductFilter();
    useEffect(()=>{
        dispatch(fetchCategories());
    },[dispatch])

        return (
            <div className="lg:px-14 sm:px-8 px-4 py-14 2xl:w-[90%] 2xl:mx-auto">
                <Filter categories={categories ? categories : []}/>
                {isLoading ? 
                (<Loader/>)
                : 
                  error ? <div className="flex justify-center items-center h-[200px]">
                    <FaExclamationTriangle className="text-slate-800 text-3xl mr-2"/>
                    <span className="text-slate-800 text-lg font-medium">{error}</span>
                    </div> :
                  <div className="min-h-[700px]">
                    <div className="pb-6 pt-14 grid 2xl:grid-cols-4 lg:grid-cols-3 sm:grid-cols-2 gap-y-6 gap-x-6">
                    {products && products.map((item,index)=><ProductCard key={index} {...item}/>)}
                    </div>
                    
                    </div>
                }
                <div className="flex justify-center pt-10">
                <PaginationComp numberofpages={pagination?.totalPages}/>
                </div>
            </div>
            
        )
}
export default Products;