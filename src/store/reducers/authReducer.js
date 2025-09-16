
const initState = {
    user:null,
    address:[]

}
export const authReducer = (state=initState,action)=>{
    switch(action.type){
        case "":
            return (<div></div>)
        default:
            return state;
    }
}