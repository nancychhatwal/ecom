const initState = {
  isLoading: false,
  error: null,
};

export const errorReducer = (state = initState, action) => {
  switch (action.type) {
    case "IS_FETCHING":
      return { ...state, isLoading: true, error: null };
    case "IS_SUCCESS":
      return { ...state, isLoading: false, error: null };
    case "IS_ERROR":
      return { ...state, isLoading: false, error: action.payload };
      case "CATEGORY_SUCCESS":
        return {
            ...state,
            categoryLoader: false,
            categoryError: null,
        };
    case "CATEGORY_LOADER":
        return {
            ...state,
            categoryLoader: true,
            categoryError: null,
            errorMessage: null,
        }
    default:
      return state;
  }
};
