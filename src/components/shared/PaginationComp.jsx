import { Pagination } from "@mui/material";
import { useLocation, useNavigate, useSearchParams } from "react-router-dom";
const PaginationComp = ({numberofpages}) =>{
    const[searchParams] = useSearchParams();
    const pathName = useLocation().pathname;
    const params = new URLSearchParams(searchParams);
    const navigate = useNavigate();
    const pageInfo = searchParams.get("page") ? Number(searchParams.get("page")) : 1;
    const onChangeHandler = (event,value)=>{
        params.set("page",value.toString());
        navigate(`${pathName}?${params}`);
    }
    return (<div>
        <Pagination count={numberofpages} page={pageInfo} defaultPage={1} siblingCount={0} boundaryCount={2} shape="rounded" onChange={onChangeHandler}/>
    </div>)
}
export default PaginationComp;