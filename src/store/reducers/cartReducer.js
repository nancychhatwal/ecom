const initState = {
    cartData:[],
    totalPrice:0,
    cartId:null
}
export const cartReducer=(state=initState,action)=>{
    switch(action.type){
        case 'ADD_TO_CART':
            const productToAdd = action.payload;
            const productAlreadyPresent = state.cartData.find((item)=>item.productId === productToAdd.productId);
//             The resulting updatedCart will be:
                // A new array with every item identical to the original, except
                // the item whose productId matches productToAdd.productId is replaced by productToAdd.
                if(productAlreadyPresent){
                
                    const updatedCart = state.cartData.map((item) => {
                        if (item.productId === productToAdd.productId) {
                            return productToAdd;
                        } else {
                            return item;
                        }
                    });
                    return {...state,cartData:updatedCart};
                }
                //Creates a new array containing all existing cart items, followed by the new item productToAdd at the end.
            else{
                const newCartArr = [...state.cartData,productToAdd];
                return {state,cartData:newCartArr};
            }

            case 'REMOVE_FROM_CART':
                const updatedCart = state.cartData.filter((item)=>item.productId !== action.payload.productId);
                return {...state,cartData:updatedCart}

            default:
                return state;
        }
    }
