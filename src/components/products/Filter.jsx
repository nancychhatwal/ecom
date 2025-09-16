import { Button, FormControl, InputLabel,MenuItem,Select, Tooltip } from "@mui/material";
import { useEffect, useState } from "react";
import { FiArrowDown, FiArrowUp, FiRefreshCw, FiSearch } from "react-icons/fi";
import { useLocation, useNavigate, useSearchParams } from "react-router-dom";

const Filter=({categories})=>{
    const[searchParams] = useSearchParams();//this is always in sync with url parameters
    const params = new URLSearchParams(searchParams);
    const pathName = useLocation().pathname;//gives current url path
    const navigate = useNavigate();

    const[currentCategory,setCurrentCategory] = useState("all");
    const[searchTerm,setSearchTerm] = useState("");
    const[sortOrder,setSortOrder] = useState("asc");

    useEffect(()=>{
        const currentSearchKeyword = searchParams.get("keyword") || "";
        const currentSortOrder = searchParams.get("sortby") || "asc"
        const currCategory = searchParams.get("category") || "all";

        setCurrentCategory(currCategory);
        setSearchTerm(currentSearchKeyword);
        setSortOrder(currentSortOrder);

    },[searchParams])

    useEffect(() => { 
        const handler = setTimeout(() => {
            if (searchTerm) {
                searchParams.set("keyword", searchTerm);
            } else {
                searchParams.delete("keyword");
            }
            navigate(`${pathName}?${searchParams.toString()}`);
        }, 700);

        return () => {
            clearTimeout(handler);
        };
    }, [searchParams, searchTerm, navigate, pathName]);

    const handleSearch=(event)=>{
        setSearchTerm(event.target.value);
    }
    const handleCategory=(event)=>{
        const val = event.target.value;
        if(val === "all"){
            params.delete("category");
        }
        else{
            params.set("category",val);
        }
        navigate(`${pathName}?${params}`);
        setCurrentCategory(event.target.value);
    }
    const toggleSortOrder = () => {
        setSortOrder((prevOrder) => ((prevOrder === "asc") ?  "desc" : "asc"));
    };
    useEffect(() => {
        // whenever sortOrder changes, update the URL and navigate
        params.set("sortby", sortOrder);
        navigate(`${pathName}?${params}`);
      }, [sortOrder]); // run when sortOrder changes

    const handleClearFilter=()=>{
        navigate({ pathname : window.location.pathname });
    }
    return (
        <div className="p-20 flex lg:flex-row flex-col-reverse lg:justify-between justify-center items-center gap-4">
             {/* SEARCH BAR */}
             <div className="relative flex items-center 2xl:w-[450px] sm:w-[420px] w-full">
                <input 
                    type="text"
                    placeholder="Search Products"
                    value={searchTerm}
                    onChange={handleSearch}
                    className="border border-gray-400 text-slate-800 rounded-md py-2 pl-10 pr-4 w-full focus:outline-hidden focus:ring-2 focus:ring-[#1976d2]"/>
                <FiSearch className="absolute left-3 text-slate-800 size={20}"/>
            </div>
        {/* CATEGORY SELECTION */}
            <div className="flex sm:flex-row flex-col gap-4 items-center">
                <FormControl variant="outlined" size="small" className="text-slate-800 border-slate-700">
                    <InputLabel>Category</InputLabel>
                    <Select className="min-w-[120px] text-slate-800 border-slate-700" labelId="category-select-label" label="Category" value={currentCategory} onChange={handleCategory}>
                        <MenuItem value="all">All</MenuItem>
                        {categories.map((item) => (
                                <MenuItem key={item.categoryId} value={item.categoryName}>
                                    {item.categoryName}
                                </MenuItem>
                            ))}
                    </Select>
                </FormControl>
                <Tooltip>
                    <Button variant="contained" color="primary" className="flex items-center gap-2 h-10" onClick={toggleSortOrder}>
                        Sort By : 
                        {sortOrder === "asc" ? <FiArrowUp size={20}/> : <FiArrowDown size={20}/>}
                        
                        </Button>
                </Tooltip>
                <button variant="contained" className="flex items-center gap-2 bg-rose-900 text-white px-3 py-2 rounded-md transition duration-300 ease-in shadow-md focus:outline-hidden" onClick={handleClearFilter}>
                        Clear Filter <FiRefreshCw size={20}/>
                </button>
            </div>
        </div>
    )
}
export default Filter;