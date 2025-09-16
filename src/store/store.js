import { configureStore } from "@reduxjs/toolkit";
import { productReducer } from "./reducers/productReducer";
import { errorReducer } from "./reducers/errorReducer";
import { cartReducer } from "./reducers/cartReducer";
import { authReducer } from "./reducers/authReducer";
localStorage.setItem("cartItems", JSON.stringify([]));
const cartItems = localStorage.getItem("cartItems") ? JSON.parse(localStorage.getItem("cartItems")) 
                                                    : [];
const user = localStorage.getItem("auth") ? JSON.parse(localStorage.get("auth")) : [];
const reduxInitState = {
    auth:{user:user}
    carts:{cartData : cartItems}
}
                                                    
const store=configureStore(
    {
        reducer:{
            products:productReducer,
            errors:errorReducer,
            carts:cartReducer,
            auth:authReducer,
        },
        preloadedState:reduxInitState

    }
)

export default store;