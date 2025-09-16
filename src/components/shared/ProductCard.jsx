import { useState } from "react";
import { FaShoppingCart } from "react-icons/fa";
import ProductViewModal from "./ProductViewModal";
import truncateText from "../../utils/truncateText";
import { useDispatch } from "react-redux";
import { addToCart } from "../../store/actions";
import toast, { Toaster } from 'react-hot-toast';
const ProductCard = ({
  productId,
  productName,
  image,
  description,
  quantity,
  price,
  discount,
  specialPrice,
}) => {
  const obj = {productId,
    productName,
    image,
    description,
    quantity,
    price,
    discount,
    specialPrice}
    //console.log("obj=>"+JSON.stringify(obj));
  const isAvailable = quantity && Number(quantity) > 0;
  const [currentProduct, setCurrentProduct] = useState("");
  const [openModal, setOpenModal] = useState(false);
  const isBtnLoader = false;
  const dispatch = useDispatch();

  const handleProductClick = (product) => {
    console.log("Product Clicked");
    setCurrentProduct(product);
    setOpenModal(true);
  };

  const addToCartHandler = (cartItem) => {
    console.log("cartItem=>"+JSON.stringify(cartItem));
    dispatch(addToCart(cartItem, 1,toast));
  };
  return (
    <div className="border rounded-lg shadow-xl overflow-hidden transition-shadow duration-300">
      <div
        onClick={() => {
          handleProductClick({
            id: productId,
            productName,
            image,
            description,
            quantity,
            price,
            discount,
            specialPrice,
          });
        }}
        className="w-full overflow-hidden aspect-1/1"
      >
        <img
          src={image}
          className="w-full h-full cursor-pointer transition-transform duration-300 transform hover:scale-105"
          alt={productName}
        ></img>
      </div>
      <div className="p-4">
        <h2
          onClick={() => {
            () => {
              handleProductClick({
                id: productId,
                productName,
                image,
                description,
                quantity,
                price,
                discount,
                specialPrice,
              });
            };
          }}
        >
          {truncateText(productName, 50)}
        </h2>
        <div className="min-h-20 max-h-20">
          <p className="text-gray-600 text-sm">{truncateText(description)}</p>
        </div>
        <div className="flex items-center justify-between">
          {specialPrice ? (
            <div className="flex flex-col">
              <span className="text-gray-400 line-through">
                ₹{Number(price).toFixed(2)}
              </span>
              <span className="text-xl font-bold text-slate-700">
                ₹{Number(specialPrice).toFixed(2)}
              </span>
            </div>
          ) : (
            <span className="text-xl font-bold text-slate-700">
              ₹{Number(price).toFixed(2)}
            </span>
          )}

          <button
            disabled={!isAvailable || isBtnLoader}
            onClick={()=>addToCartHandler({
              productId,
              productName,
              image,
              description,
              quantity,
              price,
              discount,
              specialPrice,
            })}
            className={`bg-blue-500 ${
              isAvailable ? "opacity-100 hover:bg-blue-600" : "opacity-70"
            }
                        text-white py-2 px-3 rounded-lg items-center transition-colors duration-300 w-36 flex justify-center`}
          >
            <FaShoppingCart />
            {isAvailable ? "Add to Cart" : "Stock Out"}
          </button>
        </div>
      </div>
      <ProductViewModal
        open={openModal}
        setOpen={setOpenModal}
        isAvailable={isAvailable}
        product={currentProduct}
      />
    </div>
  );
};
export default ProductCard;
