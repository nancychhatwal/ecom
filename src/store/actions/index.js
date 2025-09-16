import api from "../../api/api";
//import toast, { Toaster } from 'react-hot-toast';

export const fetchProducts=(queryString)=>async(dispatch)=>{

    try{
        dispatch({type:'IS_FETCHING'})
        const {data} = await api.get(`/public/products?${queryString}`);
        console.log("data=>"+data);
        dispatch({
            type:'FETCH_PRODUCTS',
            payload:data.content,
            pageNumber:data.pageNumber,
            pageSize:data.pageSize,
            totalElements:data.totalElements,
            totalPages:data.totalPages,
            lastPage:data.lastPage
        })
        dispatch({type:'IS_SUCCESS'})
    }
    catch(error){
        console.log(error);
        dispatch({type:'IS_ERROR',payload:error?.response?.data?.message || "Failed to fetch products!"});
    }
}

export const fetchCategories=()=>async(dispatch)=>{

    try{
        dispatch({type:'CATEGORY_LOADER'})
        const {data} = await api.get(`/public/categories`);
        console.log("data=>"+data);
        dispatch({
            type:'FETCH_CATEGORIES',
            payload:data.content,
            pageNumber:data.pageNumber,
            pageSize:data.pageSize,
            totalElements:data.totalElements,
            totalPages:data.totalPages,
            lastPage:data.lastPage
        })
        dispatch({type:'CATEGORY_SUCCESS'})
    }
    catch(error){
        console.log(error);
        dispatch({type:'IS_ERROR',payload:error?.response?.data?.message || "Failed to fetch products!"});
    }
}

export const logOutUser = (navigate) => (dispatch) => {
    dispatch({ type:"LOG_OUT" });
    localStorage.removeItem("auth");
    navigate("/login");
};

export const addToCart=(data,quantity=1,toast)=>
        (dispatch,getState)=>{
        //find the product
        //check for stock
        //if in stock ? add : error
        const {products} = getState().products;//get products from the store
        const selectedProduct = products.find((item)=>item.productId === data.productId);
        const productStockExists = selectedProduct.quantity>=quantity;
        if(productStockExists){
            //reducer will listen to this action and update the state
            dispatch({
                type:'ADD_TO_CART',
                payload:{...data,quantity:quantity}
            })
            //now the getState() will receive the updated state of the carts state
            //console.log("cartItems=>"+JSON.stringify(getState().carts.cart));
           localStorage.setItem("cartItems",JSON.stringify(getState().carts.cartData));
            toast.success('Product added to cart successfully!');
        }
        else{
            toast.error('Product is out of stock!');
        }

}

export const increaseCartQty = (cartItem,toast,currentQuantity,setCurrentQuantity) =>
(dispatch,getState)=>{
    const {products} = getState().products;
    const selectedProduct = products.find((item)=>item.productId === cartItem.productId);
    const stock = selectedProduct.quantity;
    console.log("stock=>"+stock);
    console.log("currentQuantity=>"+currentQuantity);
    if(currentQuantity+1<=stock){
        const updatedQty=currentQuantity+1;
        console.log("updatedQty=>"+updatedQty);
        setCurrentQuantity(updatedQty);
        dispatch({
            type:'ADD_TO_CART',
            payload:{...cartItem,quantity:updatedQty}
        });
        localStorage.setItem("cartItems",JSON.stringify(getState().carts.cartData));
    }
    else{
        toast.error(`${selectedProduct.productName} is currently out of stock!`);
    }
}

export const decreaseCartQty=(cartItem,currentQuantity,setCurrentQuantity)=>
(dispatch,getState)=>{
if(currentQuantity>1){
    const updatedQty=currentQuantity-1;
    setCurrentQuantity(updatedQty);
    dispatch({
        type:'ADD_TO_CART',
        payload:{...cartItem,quantity:updatedQty}
    });
    localStorage.setItem("cartItems",JSON.stringify(getState().carts.cartData));
}
}

export const removeFromCart=(cartItem,toast)=>
(dispatch,getState)=>{
    console.log("cartItem in action->"+JSON.stringify(cartItem));
    dispatch({
        type:'REMOVE_FROM_CART',
        payload:cartItem
    });
    localStorage.setItem("cartItems",JSON.stringify(getState().carts.cartData));
    toast.success(`${cartItem.productName} has been removed from the cart.`);

}

