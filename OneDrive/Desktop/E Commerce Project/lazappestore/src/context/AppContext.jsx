import React, { useState } from 'react'
import productsData from '../data/products'
import AppContext from './contextBase'

export function AppContextProvider({ children }){
  const [products] = useState(productsData)
  const [cartItems, setCartItems] = useState({})
  const [wishlist, setWishlist] = useState({})
  const [isCartOpen, setIsCartOpen] = useState(false)
  const [orders, setOrders] = useState([])
  const [user, setUser] = useState(() => {
    try {
      const raw = localStorage.getItem('lazappestore_user')
      return raw ? JSON.parse(raw) : null
    } catch {
      return null
    }
  })
  // UI design variant (svg/text). Use 'svg' to restore the first design by default.
  const [designVariant, setDesignVariant] = useState(() => {
    try {
      const raw = localStorage.getItem('lazappestore_design_variant')
      return raw || 'svg'
    } catch {
      return 'svg'
    }
  })


  function addToCart(productId){
    setCartItems(prev => ({ ...prev, [productId]: (prev[productId] || 0) + 1 }))
  }

  function updateCartQuantity(productId, qty){
    setCartItems(prev => {
      const copy = { ...prev }
      if(qty <= 0){
        delete copy[productId]
      } else {
        copy[productId] = qty
      }
      return copy
    })
  }

  function removeFromCart(productId){
    setCartItems(prev => {
      const copy = { ...prev }
      delete copy[productId]
      return copy
    })
  }

  function openCart(){ setIsCartOpen(true) }
  function closeCart(){ setIsCartOpen(false) }

  function buyNow(productId){
    // Add to cart then pretend to route to checkout
    setCartItems(prev => ({ ...prev, [productId]: (prev[productId] || 0) + 1 }))
  }

  function toggleWishlist(productId){
    setWishlist(prev => {
      const copy = { ...prev }
      if(copy[productId]) delete copy[productId]
      else copy[productId] = true
      return copy
    })
  }

  function getCartCount(){
    return Object.values(cartItems).reduce((s, n) => s + n, 0)
  }

  function getWishlistCount(){
    return Object.keys(wishlist).length
  }

  // Basic mock auth functions backed by localStorage for demo purposes
  function login(email, password){
    // For demo, we read stored users from localStorage
    const raw = localStorage.getItem('lazappestore_users') || '[]'
    const users = JSON.parse(raw)
    const found = users.find(u => u.email === email && u.password === password)
    if(found){
      setUser({ name: found.name, email: found.email })
      localStorage.setItem('lazappestore_user', JSON.stringify({ name: found.name, email: found.email }))
      return { ok: true }
    }
    return { ok: false, message: 'Invalid email or password' }
  }

  function signup(name, email, password){
    const raw = localStorage.getItem('lazappestore_users') || '[]'
    const users = JSON.parse(raw)
    const exists = users.find(u => u.email === email)
    if(exists) return { ok: false, message: 'User already exists' }
    const newUser = { name, email, password }
    users.push(newUser)
    localStorage.setItem('lazappestore_users', JSON.stringify(users))
    setUser({ name, email })
    localStorage.setItem('lazappestore_user', JSON.stringify({ name, email }))
    return { ok: true }
  }

  function logout(){
    setUser(null)
    localStorage.removeItem('lazappestore_user')
  }

  function placeOrder(payload){
    // payload: { items: [{product, qty}], shippingInfo, paymentInfo }
    const orderId = `ord_${Date.now().toString(36)}`
    const subtotal = payload.items.reduce((s, it) => s + (Number(String(it.product.offerPrice || it.product.price).replace(/[^0-9.-]+/g, '')) * it.qty), 0)
    const shipping = 0
    const tax = Math.floor(subtotal * 0.02 * 100) / 100
    const total = (Math.floor((subtotal + shipping + tax) * 100) / 100).toFixed(2)
    const order = { id: orderId, items: payload.items, shippingInfo: payload.shippingInfo || null, paymentInfo: payload.paymentInfo || null, subtotal, shipping, tax, total, createdAt: Date.now() }
    setOrders(prev => {
      const newOrders = [order, ...prev]
      try { localStorage.setItem('lazappestore_orders', JSON.stringify(newOrders)) } catch (error) { console.warn(error) }
      return newOrders
    })
    // clear the cart
    setCartItems({})
    return order
  }

  function requestPasswordReset(email){
    // Mock: check if user exists and return ok
    const raw = localStorage.getItem('lazappestore_users') || '[]'
    const users = JSON.parse(raw)
    const exists = users.find(u => u.email === email)
    if(!exists) return { ok: false, message: 'No account with that email' }
    // In an actual app you would send an email. Here, just return success.
    return { ok: true }
  }

  // Address management removed per request. Orders include shipping info in `placeOrder`.


  // Persist designVariant changes
  React.useEffect(() => {
    try { localStorage.setItem('lazappestore_design_variant', designVariant) } catch (error) { /* ignore */ }
  }, [designVariant])

  const value = { products, addToCart, updateCartQuantity, removeFromCart, cartItems, getCartCount, buyNow, wishlist, toggleWishlist, getWishlistCount, user, login, signup, logout, requestPasswordReset, orders, placeOrder, isCartOpen, openCart, closeCart, designVariant, setDesignVariant }
  return <AppContext.Provider value={value}>{children}</AppContext.Provider>
  }
