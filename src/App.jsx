import { useState } from 'react'
import './App.css'
import Products from './components/products/Products'
import Home from './components/home/Home'
import Navbar from './components/shared/Navbar'
import About from './components/About'
import Contact from './components/Contact'
import { BrowserRouter as Router,Routes,Route} from 'react-router-dom'
import { Toaster } from 'react-hot-toast'
import { Cart } from './components/cart/Cart'
function App() {
  return (
   <div>
    <Router>
      <Navbar/>
      <Routes>
      <Route path='/' element={ <Home />}/>
      <Route path='/products' element={ <Products />}/>
      <Route path='/about' element={ <About />}/>
      <Route path='/contact' element={ <Contact />}/>
      <Route path='/cart' element={ <Cart />}/>
      </Routes>
    </Router>
    <Toaster/>
   </div>
  )
}

export default App
