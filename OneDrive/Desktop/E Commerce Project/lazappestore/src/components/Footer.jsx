import React from 'react'
import { Link } from 'react-router-dom'
import { useAppContext } from '../context'
import Logo from './Logo'

function Footer() {
  const { designVariant } = useAppContext()
  return (
    <footer className="bg-[#121212] text-white">
      <div className="container mx-auto px-4 py-12">
        <div className="grid grid-cols-1 md:grid-cols-3 gap-8 items-start">
          {/* Column 1: Download App */}
          <div>
            <h3 className="font-bold text-lg mb-2">Download Our App</h3>
            <p className="text-gray-400 text-sm mb-4">Get the app for Android and iOS.</p>
            <div className="flex flex-col sm:flex-row gap-3 items-start">
              <a href="#" className="flex items-center gap-3 bg-white text-gray-900 px-4 py-2 rounded shadow-sm">
                <svg className="w-6 h-6" viewBox="0 0 24 24" fill="currentColor">
                  <path d="M3.609 1.814L13.792 12 3.61 22.186a1.8 1.8 0 0 1-.61-1.36V3.174c0-.51.22-.993.61-1.36zM16.955 11h5.088a.5.5 0 0 1 .4.8l-2.4 3.2a.5.5 0 0 1-.8 0l-2.4-3.2a.5.5 0 0 1 .4-.8z"/>
                  <path d="M15.832 12l4.8 6.4a.5.5 0 0 1-.4.8h-4.8a.5.5 0 0 1-.4-.8l4.8-6.4z"/>
                </svg>
                <div>
                  <div className="text-xs">GET IT ON</div>
                  <div className="font-bold text-sm">Google Play</div>
                </div>
              </a>
              <a href="#" className="flex items-center gap-3 bg-white text-gray-900 px-4 py-2 rounded shadow-sm">
                <svg className="w-6 h-6" viewBox="0 0 24 24" fill="currentColor">
                  <path d="M18.71 19.5c-.83 1.24-1.71 2.45-3.05 2.47-1.34.03-1.77-.79-3.29-.79-1.53 0-2 .77-3.27.82-1.31.05-2.3-1.32-3.14-2.53-1.71-2.47-3-6.97-1.25-10.01.88-1.52 2.45-2.47 4.16-2.5 1.3-.03 2.52.87 3.32.87.79 0 2.27-1.07 3.83-.91.65.03 2.48.26 3.66 1.86-.09.06-2.19 1.28-2.17 3.82.02 3.02 2.65 4.01 2.68 4.02-.03.09-.46 1.58-1.52 3.12zM13 3.5c.73-.83 1.94-1.46 2.94-1.5.13 1.17-.34 2.35-1.04 3.19-.69.85-1.83 1.51-2.95 1.42-.15-1.1.41-2.26 1.05-3.11z"/>
                </svg>
                <div>
                  <div className="text-xs">Download on the</div>
                  <div className="font-bold text-sm">App Store</div>
                </div>
              </a>
            </div>
          </div>

          {/* Column 2: No empty spacing column; used 3-column layout */}

          {/* Column 3: Logo and Mission */}
          <div className="flex flex-col items-center text-center">
            {/* Use the central Logo component for consistent branding */}
            <div className="mb-3">
              {/* Respect app-level design variant to keep logo consistent */}
              <Logo size="lg" variant={designVariant} />
            </div>
            <p className="text-gray-400 text-sm max-w-[300px]">
              Our purpose is to sustainably make the pleasure and benefits of shopping accessible to the many.
            </p>
          </div>

          {/* Column 4: Links */}
          <div className="flex justify-end">
            <div className="grid grid-cols-1 sm:grid-cols-2 gap-8 md:text-right">
            <div>
              <h4 className="font-bold text-lg mb-4">Useful Links</h4>
              <ul className="space-y-2 text-sm text-gray-300">
                <li><Link to="/coupons" className="hover:text-white">Coupons</Link></li>
                <li><Link to="/blog" className="hover:text-white">Blog Post</Link></li>
                <li><Link to="/return-policy" className="hover:text-white">Return Policy</Link></li>
                <li><Link to="/affiliate" className="hover:text-white">Join Affiliate</Link></li>
              </ul>
            </div>
            <div>
              <h4 className="font-bold text-lg mb-4">Follow Us</h4>
              <ul className="space-y-2 text-sm text-gray-300">
                <li><Link to="/facebook" className="hover:text-white">Facebook</Link></li>
                <li><Link to="/twitter" className="hover:text-white">Twitter</Link></li>
                <li><Link to="/instagram" className="hover:text-white">Instagram</Link></li>
                <li><Link to="/youtube" className="hover:text-white">YouTube</Link></li>
              </ul>
            </div>
            </div>
          </div>
        </div>
      </div>
      <div className="border-t border-gray-700">
        <div className="container mx-auto px-6 py-4 text-center text-sm text-gray-400">
          © {new Date().getFullYear()} LazappeStore. All Rights Reserved.
        </div>
      </div>
    </footer>
  )
}

export default Footer
